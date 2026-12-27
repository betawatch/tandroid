// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j2h {
    public static final jr6 j = new jr6("ApplicationAnalytics", null);
    public final mgg a;
    public final chf b;
    public final iah c;
    public final SharedPreferences f;
    public s6h g;
    public kg1 h;
    public boolean i;
    public final mp9 e = new mp9(Looper.getMainLooper(), (byte) 3);
    public final xmf d = new xmf((Object) this, (byte) 3);

    public j2h(SharedPreferences sharedPreferences, mgg mggVar, chf chfVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = mggVar;
        this.b = chfVar;
        this.c = new iah(str, bundle);
    }

    public static void a(j2h j2hVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        j2hVar.c();
        j2hVar.a.a(j2hVar.c.a(j2hVar.g, i), q28.E3);
        j2hVar.e.removeCallbacks(j2hVar.d);
        if (j2hVar.i) {
            return;
        }
        j2hVar.g = null;
    }

    public static void b(j2h j2hVar) {
        s6h s6hVar = j2hVar.g;
        SharedPreferences sharedPreferences = j2hVar.f;
        s6hVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        s6h.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", s6hVar.b);
        edit.putString("receiver_metrics_id", s6hVar.c);
        edit.putLong("analytics_session_id", s6hVar.d);
        edit.putInt("event_sequence_number", s6hVar.e);
        edit.putString("receiver_session_id", s6hVar.f);
        edit.putInt("device_capabilities", s6hVar.g);
        edit.putString("device_model_name", s6hVar.h);
        edit.putInt("analytics_session_start_type", s6hVar.j);
        edit.putBoolean("is_output_switcher_enabled", s6hVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        s6h s6hVar;
        if (!f()) {
            jr6 jr6Var = j;
            Log.w(jr6Var.a, jr6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
            d();
            return;
        }
        kg1 kg1Var = this.h;
        if (kg1Var != null) {
            t2h.e("Must be called from the main thread.");
            castDevice = kg1Var.k;
        } else {
            castDevice = null;
        }
        if (castDevice != null) {
            String str = castDevice.x;
            if (!TextUtils.equals(this.g.c, str) && (s6hVar = this.g) != null) {
                s6hVar.c = str;
                s6hVar.g = castDevice.r;
                s6hVar.h = castDevice.e;
            }
        }
        t2h.h(this.g);
    }

    public final void d() {
        CastDevice castDevice;
        s6h s6hVar;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        s6h s6hVar2 = new s6h(this.b);
        s6h.l++;
        this.g = s6hVar2;
        kg1 kg1Var = this.h;
        s6hVar2.i = kg1Var != null && kg1Var.g.f;
        jr6 jr6Var = gg1.l;
        t2h.e("Must be called from the main thread.");
        gg1 gg1Var = gg1.n;
        t2h.h(gg1Var);
        t2h.e("Must be called from the main thread.");
        s6hVar2.b = gg1Var.e.a;
        kg1 kg1Var2 = this.h;
        if (kg1Var2 == null) {
            castDevice = null;
        } else {
            t2h.e("Must be called from the main thread.");
            castDevice = kg1Var2.k;
        }
        if (castDevice != null && (s6hVar = this.g) != null) {
            s6hVar.c = castDevice.x;
            s6hVar.g = castDevice.r;
            s6hVar.h = castDevice.e;
        }
        s6h s6hVar3 = this.g;
        t2h.h(s6hVar3);
        kg1 kg1Var3 = this.h;
        s6hVar3.j = kg1Var3 != null ? kg1Var3.e() : 0;
        t2h.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        jr6 jr6Var = j;
        if (this.g == null) {
            jr6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        jr6 jr6Var2 = gg1.l;
        t2h.e("Must be called from the main thread.");
        gg1 gg1Var = gg1.n;
        t2h.h(gg1Var);
        t2h.e("Must be called from the main thread.");
        String str2 = gg1Var.e.a;
        if (str2 == null || (str = this.g.b) == null || !TextUtils.equals(str, str2)) {
            jr6Var.b("The analytics session doesn't match the application ID %s", str2);
            return false;
        }
        t2h.h(this.g);
        return true;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        t2h.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
