// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n2f {
    public static final ph6 j = new ph6("ApplicationAnalytics", null);
    public final pge a;
    public final ahd b;
    public final maf c;
    public final SharedPreferences f;
    public v6f g;
    public ae1 h;
    public boolean i;
    public final ud9 e = new ud9(Looper.getMainLooper(), (byte) 3);
    public final zmd d = new zmd((Object) this, (byte) 3);

    public n2f(SharedPreferences sharedPreferences, pge pgeVar, ahd ahdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = pgeVar;
        this.b = ahdVar;
        this.c = new maf(str, bundle);
    }

    public static void a(n2f n2fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        n2fVar.c();
        n2fVar.a.a(n2fVar.c.a(n2fVar.g, i), nr7.E3);
        n2fVar.e.removeCallbacks(n2fVar.d);
        if (n2fVar.i) {
            return;
        }
        n2fVar.g = null;
    }

    public static void b(n2f n2fVar) {
        v6f v6fVar = n2fVar.g;
        SharedPreferences sharedPreferences = n2fVar.f;
        v6fVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        v6f.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", v6fVar.b);
        edit.putString("receiver_metrics_id", v6fVar.c);
        edit.putLong("analytics_session_id", v6fVar.d);
        edit.putInt("event_sequence_number", v6fVar.e);
        edit.putString("receiver_session_id", v6fVar.f);
        edit.putInt("device_capabilities", v6fVar.g);
        edit.putString("device_model_name", v6fVar.h);
        edit.putInt("analytics_session_start_type", v6fVar.j);
        edit.putBoolean("is_output_switcher_enabled", v6fVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        v6f v6fVar;
        if (!f()) {
            ph6 ph6Var = j;
            Log.w(ph6Var.a, ph6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
            d();
            return;
        }
        ae1 ae1Var = this.h;
        if (ae1Var != null) {
            w1f.e("Must be called from the main thread.");
            castDevice = ae1Var.k;
        } else {
            castDevice = null;
        }
        if (castDevice != null) {
            String str = castDevice.x;
            if (!TextUtils.equals(this.g.c, str) && (v6fVar = this.g) != null) {
                v6fVar.c = str;
                v6fVar.g = castDevice.r;
                v6fVar.h = castDevice.e;
            }
        }
        w1f.h(this.g);
    }

    public final void d() {
        CastDevice castDevice;
        v6f v6fVar;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        v6f v6fVar2 = new v6f(this.b);
        v6f.l++;
        this.g = v6fVar2;
        ae1 ae1Var = this.h;
        v6fVar2.i = ae1Var != null && ae1Var.g.f;
        ph6 ph6Var = wd1.l;
        w1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        w1f.h(wd1Var);
        w1f.e("Must be called from the main thread.");
        v6fVar2.b = wd1Var.e.a;
        ae1 ae1Var2 = this.h;
        if (ae1Var2 == null) {
            castDevice = null;
        } else {
            w1f.e("Must be called from the main thread.");
            castDevice = ae1Var2.k;
        }
        if (castDevice != null && (v6fVar = this.g) != null) {
            v6fVar.c = castDevice.x;
            v6fVar.g = castDevice.r;
            v6fVar.h = castDevice.e;
        }
        v6f v6fVar3 = this.g;
        w1f.h(v6fVar3);
        ae1 ae1Var3 = this.h;
        v6fVar3.j = ae1Var3 != null ? ae1Var3.e() : 0;
        w1f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        ph6 ph6Var = j;
        if (this.g == null) {
            ph6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        ph6 ph6Var2 = wd1.l;
        w1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        w1f.h(wd1Var);
        w1f.e("Must be called from the main thread.");
        String str2 = wd1Var.e.a;
        if (str2 == null || (str = this.g.b) == null || !TextUtils.equals(str, str2)) {
            ph6Var.b("The analytics session doesn't match the application ID %s", str2);
            return false;
        }
        w1f.h(this.g);
        return true;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        w1f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
