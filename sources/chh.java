// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class chh {
    public static final lr6 i = new lr6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static chh k;
    public final big a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final lq9 e = new lq9(Looper.getMainLooper(), (byte) 3);
    public final mof d = new mof(this, (byte) 4);

    public chh(SharedPreferences sharedPreferences, big bigVar, String str) {
        this.b = sharedPreferences;
        this.a = bigVar;
        this.c = str;
    }

    public static void a(edh edhVar) {
        chh chhVar;
        if (!big.j || (chhVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = chhVar.b;
        String num = Integer.toString(edhVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = w50.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = w50.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        chhVar.f.add(edhVar);
        chhVar.e.post(chhVar.d);
    }

    public static edh b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return edh.b;
            case 1:
                return edh.c;
            case 2:
                return edh.d;
            case 3:
                return edh.e;
            case 4:
                return edh.f;
            case 5:
                return edh.h;
            case 6:
                return edh.n;
            case 7:
                return edh.r;
            case 8:
                return edh.s;
            case 9:
                return edh.w;
            case 10:
                return edh.x;
            case 11:
                return edh.y;
            case 12:
                return edh.H;
            case 13:
                return edh.I;
            case 14:
                return edh.J;
            case 15:
                return edh.K;
            case 16:
                return edh.L;
            case 17:
                return edh.M;
            case 18:
                return edh.N;
            case 19:
                return edh.O;
            case 20:
                return edh.P;
            case 21:
                return edh.Q;
            case 22:
                return edh.R;
            case 23:
                return edh.S;
            case 24:
                return edh.T;
            case 25:
                return edh.U;
            case 26:
                return edh.V;
            case 27:
                return edh.W;
            case 28:
                return edh.X;
            case 29:
                return edh.Y;
            case e38.S /* 30 */:
                return edh.Z;
            case 31:
                return edh.a0;
            case 32:
                return edh.b0;
            case 33:
                return edh.c0;
            case 34:
                return edh.d0;
            case 35:
                return edh.e0;
            case 36:
                return edh.f0;
            case 37:
                return edh.g0;
            case 38:
                return edh.h0;
            case 39:
                return edh.i0;
            case 40:
                return edh.j0;
            case 41:
                return edh.k0;
            case 42:
                return edh.l0;
            case 43:
                return edh.m0;
            case 44:
                return edh.n0;
            case 45:
                return edh.o0;
            case 46:
                return edh.p0;
            case 47:
                return edh.q0;
            case 48:
                return edh.r0;
            case 49:
                return edh.s0;
            case 50:
                return edh.t0;
            case e38.n0 /* 51 */:
                return edh.u0;
            case e38.o0 /* 52 */:
                return edh.v0;
            case e38.p0 /* 53 */:
                return edh.w0;
            case e38.q0 /* 54 */:
                return edh.x0;
            case e38.r0 /* 55 */:
                return edh.y0;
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
