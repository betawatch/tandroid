// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rgf {
    public static final ji6 i = new ji6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static rgf k;
    public final phe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final le9 e = new le9(Looper.getMainLooper(), (byte) 3);
    public final aod d = new aod(this, (byte) 4);

    public rgf(SharedPreferences sharedPreferences, phe pheVar, String str) {
        this.b = sharedPreferences;
        this.a = pheVar;
        this.c = str;
    }

    public static void a(tcf tcfVar) {
        rgf rgfVar;
        if (!phe.j || (rgfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = rgfVar.b;
        String num = Integer.toString(tcfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = z00.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = z00.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        rgfVar.f.add(tcfVar);
        rgfVar.e.post(rgfVar.d);
    }

    public static tcf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return tcf.b;
            case 1:
                return tcf.c;
            case 2:
                return tcf.d;
            case 3:
                return tcf.e;
            case 4:
                return tcf.f;
            case 5:
                return tcf.h;
            case 6:
                return tcf.n;
            case 7:
                return tcf.r;
            case 8:
                return tcf.s;
            case 9:
                return tcf.w;
            case 10:
                return tcf.x;
            case 11:
                return tcf.y;
            case 12:
                return tcf.E;
            case 13:
                return tcf.F;
            case 14:
                return tcf.G;
            case 15:
                return tcf.H;
            case 16:
                return tcf.I;
            case 17:
                return tcf.J;
            case 18:
                return tcf.K;
            case 19:
                return tcf.L;
            case 20:
                return tcf.M;
            case 21:
                return tcf.N;
            case 22:
                return tcf.O;
            case 23:
                return tcf.P;
            case 24:
                return tcf.Q;
            case 25:
                return tcf.R;
            case 26:
                return tcf.S;
            case 27:
                return tcf.T;
            case 28:
                return tcf.U;
            case 29:
                return tcf.V;
            case es7.S /* 30 */:
                return tcf.W;
            case 31:
                return tcf.X;
            case 32:
                return tcf.Y;
            case 33:
                return tcf.Z;
            case 34:
                return tcf.a0;
            case 35:
                return tcf.b0;
            case 36:
                return tcf.c0;
            case 37:
                return tcf.d0;
            case 38:
                return tcf.e0;
            case 39:
                return tcf.f0;
            case 40:
                return tcf.g0;
            case 41:
                return tcf.h0;
            case 42:
                return tcf.i0;
            case 43:
                return tcf.j0;
            case 44:
                return tcf.k0;
            case 45:
                return tcf.l0;
            case 46:
                return tcf.m0;
            case 47:
                return tcf.n0;
            case 48:
                return tcf.o0;
            case 49:
                return tcf.p0;
            case 50:
                return tcf.q0;
            case es7.n0 /* 51 */:
                return tcf.r0;
            case es7.o0 /* 52 */:
                return tcf.s0;
            case es7.p0 /* 53 */:
                return tcf.t0;
            case es7.q0 /* 54 */:
                return tcf.u0;
            case es7.r0 /* 55 */:
                return tcf.v0;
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
