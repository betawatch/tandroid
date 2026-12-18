// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jvf {
    public static final jq6 i = new jq6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static jvf k;
    public final hwe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final yo9 e = new yo9(Looper.getMainLooper(), (byte) 3);
    public final cee d = new cee(this, (byte) 3);

    public jvf(SharedPreferences sharedPreferences, hwe hweVar, String str) {
        this.b = sharedPreferences;
        this.a = hweVar;
        this.c = str;
    }

    public static void a(krf krfVar) {
        jvf jvfVar;
        if (!hwe.j || (jvfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = jvfVar.b;
        String num = Integer.toString(krfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = y40.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = y40.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        jvfVar.f.add(krfVar);
        jvfVar.e.post(jvfVar.d);
    }

    public static krf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return krf.b;
            case 1:
                return krf.c;
            case 2:
                return krf.d;
            case 3:
                return krf.e;
            case 4:
                return krf.f;
            case 5:
                return krf.h;
            case 6:
                return krf.n;
            case 7:
                return krf.r;
            case 8:
                return krf.s;
            case 9:
                return krf.w;
            case 10:
                return krf.x;
            case 11:
                return krf.y;
            case 12:
                return krf.H;
            case 13:
                return krf.I;
            case 14:
                return krf.J;
            case 15:
                return krf.K;
            case 16:
                return krf.L;
            case 17:
                return krf.M;
            case 18:
                return krf.N;
            case 19:
                return krf.O;
            case 20:
                return krf.P;
            case 21:
                return krf.Q;
            case 22:
                return krf.R;
            case 23:
                return krf.S;
            case 24:
                return krf.T;
            case 25:
                return krf.U;
            case 26:
                return krf.V;
            case 27:
                return krf.W;
            case 28:
                return krf.X;
            case 29:
                return krf.Y;
            case v18.S /* 30 */:
                return krf.Z;
            case 31:
                return krf.a0;
            case 32:
                return krf.b0;
            case 33:
                return krf.c0;
            case 34:
                return krf.d0;
            case 35:
                return krf.e0;
            case 36:
                return krf.f0;
            case 37:
                return krf.g0;
            case 38:
                return krf.h0;
            case 39:
                return krf.i0;
            case 40:
                return krf.j0;
            case 41:
                return krf.k0;
            case 42:
                return krf.l0;
            case 43:
                return krf.m0;
            case 44:
                return krf.n0;
            case 45:
                return krf.o0;
            case 46:
                return krf.p0;
            case 47:
                return krf.q0;
            case 48:
                return krf.r0;
            case 49:
                return krf.s0;
            case 50:
                return krf.t0;
            case v18.n0 /* 51 */:
                return krf.u0;
            case v18.o0 /* 52 */:
                return krf.v0;
            case v18.p0 /* 53 */:
                return krf.w0;
            case v18.q0 /* 54 */:
                return krf.x0;
            case v18.r0 /* 55 */:
                return krf.y0;
            default:
                return null;
        }
    }

    public final void c(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences.Editor edit = this.b.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        edit.apply();
    }
}
