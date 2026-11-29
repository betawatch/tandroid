// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class idf {
    public static final hg6 i = new hg6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static idf k;
    public final gee a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final tb9 e = new tb9(Looper.getMainLooper(), (byte) 3);
    public final cwd d = new cwd(this, (byte) 2);

    public idf(SharedPreferences sharedPreferences, gee geeVar, String str) {
        this.b = sharedPreferences;
        this.a = geeVar;
        this.c = str;
    }

    public static void a(k9f k9fVar) {
        idf idfVar;
        if (!gee.j || (idfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = idfVar.b;
        String num = Integer.toString(k9fVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = b10.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = b10.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        idfVar.f.add(k9fVar);
        idfVar.e.post(idfVar.d);
    }

    public static k9f b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return k9f.b;
            case 1:
                return k9f.c;
            case 2:
                return k9f.d;
            case 3:
                return k9f.e;
            case 4:
                return k9f.f;
            case 5:
                return k9f.h;
            case 6:
                return k9f.n;
            case 7:
                return k9f.r;
            case 8:
                return k9f.s;
            case 9:
                return k9f.w;
            case 10:
                return k9f.x;
            case 11:
                return k9f.y;
            case 12:
                return k9f.E;
            case 13:
                return k9f.F;
            case 14:
                return k9f.G;
            case 15:
                return k9f.H;
            case 16:
                return k9f.I;
            case 17:
                return k9f.J;
            case 18:
                return k9f.K;
            case 19:
                return k9f.L;
            case 20:
                return k9f.M;
            case 21:
                return k9f.N;
            case 22:
                return k9f.O;
            case 23:
                return k9f.P;
            case 24:
                return k9f.Q;
            case 25:
                return k9f.R;
            case 26:
                return k9f.S;
            case 27:
                return k9f.T;
            case 28:
                return k9f.U;
            case 29:
                return k9f.V;
            case op7.S /* 30 */:
                return k9f.W;
            case 31:
                return k9f.X;
            case 32:
                return k9f.Y;
            case 33:
                return k9f.Z;
            case 34:
                return k9f.a0;
            case 35:
                return k9f.b0;
            case 36:
                return k9f.c0;
            case 37:
                return k9f.d0;
            case 38:
                return k9f.e0;
            case 39:
                return k9f.f0;
            case 40:
                return k9f.g0;
            case 41:
                return k9f.h0;
            case 42:
                return k9f.i0;
            case 43:
                return k9f.j0;
            case 44:
                return k9f.k0;
            case 45:
                return k9f.l0;
            case 46:
                return k9f.m0;
            case 47:
                return k9f.n0;
            case 48:
                return k9f.o0;
            case 49:
                return k9f.p0;
            case 50:
                return k9f.q0;
            case op7.n0 /* 51 */:
                return k9f.r0;
            case op7.o0 /* 52 */:
                return k9f.s0;
            case op7.p0 /* 53 */:
                return k9f.t0;
            case op7.q0 /* 54 */:
                return k9f.u0;
            case op7.r0 /* 55 */:
                return k9f.v0;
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
