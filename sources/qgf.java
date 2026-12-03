// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qgf {
    public static final ki6 i = new ki6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static qgf k;
    public final ohe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final le9 e = new le9(Looper.getMainLooper(), (byte) 3);
    public final znd d = new znd(this, (byte) 4);

    public qgf(SharedPreferences sharedPreferences, ohe oheVar, String str) {
        this.b = sharedPreferences;
        this.a = oheVar;
        this.c = str;
    }

    public static void a(scf scfVar) {
        qgf qgfVar;
        if (!ohe.j || (qgfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = qgfVar.b;
        String num = Integer.toString(scfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = a10.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = a10.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        qgfVar.f.add(scfVar);
        qgfVar.e.post(qgfVar.d);
    }

    public static scf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return scf.b;
            case 1:
                return scf.c;
            case 2:
                return scf.d;
            case 3:
                return scf.e;
            case 4:
                return scf.f;
            case 5:
                return scf.h;
            case 6:
                return scf.n;
            case 7:
                return scf.r;
            case 8:
                return scf.s;
            case 9:
                return scf.w;
            case 10:
                return scf.x;
            case 11:
                return scf.y;
            case 12:
                return scf.E;
            case 13:
                return scf.F;
            case 14:
                return scf.G;
            case 15:
                return scf.H;
            case 16:
                return scf.I;
            case 17:
                return scf.J;
            case 18:
                return scf.K;
            case 19:
                return scf.L;
            case 20:
                return scf.M;
            case 21:
                return scf.N;
            case 22:
                return scf.O;
            case 23:
                return scf.P;
            case 24:
                return scf.Q;
            case 25:
                return scf.R;
            case 26:
                return scf.S;
            case 27:
                return scf.T;
            case 28:
                return scf.U;
            case 29:
                return scf.V;
            case es7.S /* 30 */:
                return scf.W;
            case 31:
                return scf.X;
            case 32:
                return scf.Y;
            case 33:
                return scf.Z;
            case 34:
                return scf.a0;
            case 35:
                return scf.b0;
            case 36:
                return scf.c0;
            case 37:
                return scf.d0;
            case 38:
                return scf.e0;
            case 39:
                return scf.f0;
            case 40:
                return scf.g0;
            case 41:
                return scf.h0;
            case 42:
                return scf.i0;
            case 43:
                return scf.j0;
            case 44:
                return scf.k0;
            case 45:
                return scf.l0;
            case 46:
                return scf.m0;
            case 47:
                return scf.n0;
            case 48:
                return scf.o0;
            case 49:
                return scf.p0;
            case 50:
                return scf.q0;
            case es7.n0 /* 51 */:
                return scf.r0;
            case es7.o0 /* 52 */:
                return scf.s0;
            case es7.p0 /* 53 */:
                return scf.t0;
            case es7.q0 /* 54 */:
                return scf.u0;
            case es7.r0 /* 55 */:
                return scf.v0;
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
