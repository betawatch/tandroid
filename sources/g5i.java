// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g5i {
    public static final dg6 j = new dg6("ApplicationAnalytics", null);
    public final kjh a;
    public final bkg b;
    public final gdi c;
    public final SharedPreferences f;
    public q9i g;
    public ie1 h;
    public boolean i;
    public final v99 e = new v99(Looper.getMainLooper(), (byte) 3);
    public final g9g d = new g9g(this, 13);

    public g5i(SharedPreferences sharedPreferences, kjh kjhVar, bkg bkgVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = kjhVar;
        this.b = bkgVar;
        this.c = new gdi(str, bundle);
    }

    public static void a(g5i g5iVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        g5iVar.c();
        g5iVar.a.a(g5iVar.c.a(g5iVar.g, i), jq7.E3);
        g5iVar.e.removeCallbacks(g5iVar.d);
        if (g5iVar.i) {
            return;
        }
        g5iVar.g = null;
    }

    public static void b(g5i g5iVar) {
        q9i q9iVar = g5iVar.g;
        SharedPreferences sharedPreferences = g5iVar.f;
        q9iVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        q9i.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", q9iVar.b);
        edit.putString("receiver_metrics_id", q9iVar.c);
        edit.putLong("analytics_session_id", q9iVar.d);
        edit.putInt("event_sequence_number", q9iVar.e);
        edit.putString("receiver_session_id", q9iVar.f);
        edit.putInt("device_capabilities", q9iVar.g);
        edit.putString("device_model_name", q9iVar.h);
        edit.putInt("analytics_session_start_type", q9iVar.j);
        edit.putBoolean("is_output_switcher_enabled", q9iVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        q9i q9iVar;
        if (!f()) {
            dg6 dg6Var = j;
            Log.w(dg6Var.a, dg6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
            d();
            return;
        }
        ie1 ie1Var = this.h;
        if (ie1Var != null) {
            c7i.e("Must be called from the main thread.");
            castDevice = ie1Var.k;
        } else {
            castDevice = null;
        }
        if (castDevice != null) {
            String str = castDevice.x;
            if (!TextUtils.equals(this.g.c, str) && (q9iVar = this.g) != null) {
                q9iVar.c = str;
                q9iVar.g = castDevice.r;
                q9iVar.h = castDevice.e;
            }
        }
        c7i.h(this.g);
    }

    public final void d() {
        CastDevice castDevice;
        q9i q9iVar;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        q9i q9iVar2 = new q9i(this.b);
        q9i.l++;
        this.g = q9iVar2;
        ie1 ie1Var = this.h;
        q9iVar2.i = ie1Var != null && ie1Var.g.f;
        dg6 dg6Var = ee1.l;
        c7i.e("Must be called from the main thread.");
        ee1 ee1Var = ee1.n;
        c7i.h(ee1Var);
        c7i.e("Must be called from the main thread.");
        q9iVar2.b = ee1Var.e.a;
        ie1 ie1Var2 = this.h;
        if (ie1Var2 == null) {
            castDevice = null;
        } else {
            c7i.e("Must be called from the main thread.");
            castDevice = ie1Var2.k;
        }
        if (castDevice != null && (q9iVar = this.g) != null) {
            q9iVar.c = castDevice.x;
            q9iVar.g = castDevice.r;
            q9iVar.h = castDevice.e;
        }
        q9i q9iVar3 = this.g;
        c7i.h(q9iVar3);
        ie1 ie1Var3 = this.h;
        q9iVar3.j = ie1Var3 != null ? ie1Var3.e() : 0;
        c7i.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        dg6 dg6Var = j;
        if (this.g == null) {
            dg6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        dg6 dg6Var2 = ee1.l;
        c7i.e("Must be called from the main thread.");
        ee1 ee1Var = ee1.n;
        c7i.h(ee1Var);
        c7i.e("Must be called from the main thread.");
        String str2 = ee1Var.e.a;
        if (str2 == null || (str = this.g.b) == null || !TextUtils.equals(str, str2)) {
            dg6Var.b("The analytics session doesn't match the application ID %s", str2);
            return false;
        }
        c7i.h(this.g);
        return true;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        c7i.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
