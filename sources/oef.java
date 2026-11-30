// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class oef {
    public static final rg6 i = new rg6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static oef k;
    public final mfe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final qc9 e = new qc9(Looper.getMainLooper(), (byte) 3);
    public final ixd d = new ixd(this, (byte) 2);

    public oef(SharedPreferences sharedPreferences, mfe mfeVar, String str) {
        this.b = sharedPreferences;
        this.a = mfeVar;
        this.c = str;
    }

    public static void a(qaf qafVar) {
        oef oefVar;
        if (!mfe.j || (oefVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = oefVar.b;
        String num = Integer.toString(qafVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = b00.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = b00.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        oefVar.f.add(qafVar);
        oefVar.e.post(oefVar.d);
    }

    public static qaf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return qaf.b;
            case 1:
                return qaf.c;
            case 2:
                return qaf.d;
            case 3:
                return qaf.e;
            case 4:
                return qaf.f;
            case 5:
                return qaf.h;
            case 6:
                return qaf.n;
            case 7:
                return qaf.r;
            case 8:
                return qaf.s;
            case 9:
                return qaf.w;
            case 10:
                return qaf.x;
            case 11:
                return qaf.y;
            case 12:
                return qaf.E;
            case 13:
                return qaf.F;
            case 14:
                return qaf.G;
            case 15:
                return qaf.H;
            case 16:
                return qaf.I;
            case 17:
                return qaf.J;
            case 18:
                return qaf.K;
            case 19:
                return qaf.L;
            case 20:
                return qaf.M;
            case 21:
                return qaf.N;
            case 22:
                return qaf.O;
            case 23:
                return qaf.P;
            case 24:
                return qaf.Q;
            case 25:
                return qaf.R;
            case 26:
                return qaf.S;
            case 27:
                return qaf.T;
            case 28:
                return qaf.U;
            case 29:
                return qaf.V;
            case lq7.S /* 30 */:
                return qaf.W;
            case 31:
                return qaf.X;
            case 32:
                return qaf.Y;
            case 33:
                return qaf.Z;
            case 34:
                return qaf.a0;
            case 35:
                return qaf.b0;
            case 36:
                return qaf.c0;
            case 37:
                return qaf.d0;
            case 38:
                return qaf.e0;
            case 39:
                return qaf.f0;
            case 40:
                return qaf.g0;
            case 41:
                return qaf.h0;
            case 42:
                return qaf.i0;
            case 43:
                return qaf.j0;
            case 44:
                return qaf.k0;
            case 45:
                return qaf.l0;
            case 46:
                return qaf.m0;
            case 47:
                return qaf.n0;
            case 48:
                return qaf.o0;
            case 49:
                return qaf.p0;
            case 50:
                return qaf.q0;
            case lq7.n0 /* 51 */:
                return qaf.r0;
            case lq7.o0 /* 52 */:
                return qaf.s0;
            case lq7.p0 /* 53 */:
                return qaf.t0;
            case lq7.q0 /* 54 */:
                return qaf.u0;
            case lq7.r0 /* 55 */:
                return qaf.v0;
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
