// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class rff {
    public static final oh6 i = new oh6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static rff k;
    public final qge a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final vd9 e = new vd9(Looper.getMainLooper(), (byte) 3);
    public final and d = new and(this, (byte) 4);

    public rff(SharedPreferences sharedPreferences, qge qgeVar, String str) {
        this.b = sharedPreferences;
        this.a = qgeVar;
        this.c = str;
    }

    public static void a(tbf tbfVar) {
        rff rffVar;
        if (!qge.j || (rffVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = rffVar.b;
        String num = Integer.toString(tbfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = m00.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = m00.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        rffVar.f.add(tbfVar);
        rffVar.e.post(rffVar.d);
    }

    public static tbf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return tbf.b;
            case 1:
                return tbf.c;
            case 2:
                return tbf.d;
            case 3:
                return tbf.e;
            case 4:
                return tbf.f;
            case 5:
                return tbf.h;
            case 6:
                return tbf.n;
            case 7:
                return tbf.r;
            case 8:
                return tbf.s;
            case 9:
                return tbf.w;
            case 10:
                return tbf.x;
            case 11:
                return tbf.y;
            case 12:
                return tbf.E;
            case 13:
                return tbf.F;
            case 14:
                return tbf.G;
            case 15:
                return tbf.H;
            case 16:
                return tbf.I;
            case 17:
                return tbf.J;
            case 18:
                return tbf.K;
            case 19:
                return tbf.L;
            case 20:
                return tbf.M;
            case 21:
                return tbf.N;
            case 22:
                return tbf.O;
            case 23:
                return tbf.P;
            case 24:
                return tbf.Q;
            case 25:
                return tbf.R;
            case 26:
                return tbf.S;
            case 27:
                return tbf.T;
            case 28:
                return tbf.U;
            case 29:
                return tbf.V;
            case or7.S /* 30 */:
                return tbf.W;
            case 31:
                return tbf.X;
            case 32:
                return tbf.Y;
            case 33:
                return tbf.Z;
            case 34:
                return tbf.a0;
            case 35:
                return tbf.b0;
            case 36:
                return tbf.c0;
            case 37:
                return tbf.d0;
            case 38:
                return tbf.e0;
            case 39:
                return tbf.f0;
            case 40:
                return tbf.g0;
            case 41:
                return tbf.h0;
            case 42:
                return tbf.i0;
            case 43:
                return tbf.j0;
            case 44:
                return tbf.k0;
            case 45:
                return tbf.l0;
            case 46:
                return tbf.m0;
            case 47:
                return tbf.n0;
            case 48:
                return tbf.o0;
            case 49:
                return tbf.p0;
            case 50:
                return tbf.q0;
            case or7.n0 /* 51 */:
                return tbf.r0;
            case or7.o0 /* 52 */:
                return tbf.s0;
            case or7.p0 /* 53 */:
                return tbf.t0;
            case or7.q0 /* 54 */:
                return tbf.u0;
            case or7.r0 /* 55 */:
                return tbf.v0;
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
