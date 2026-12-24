// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kof {
    public static final ql6 i = new ql6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static kof k;
    public final jpe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final yj9 e = new yj9(Looper.getMainLooper(), (byte) 3);
    public final uvd d = new uvd(this, (byte) 4);

    public kof(SharedPreferences sharedPreferences, jpe jpeVar, String str) {
        this.b = sharedPreferences;
        this.a = jpeVar;
        this.c = str;
    }

    public static void a(mkf mkfVar) {
        kof kofVar;
        if (!jpe.j || (kofVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = kofVar.b;
        String num = Integer.toString(mkfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String j2 = o40.j("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(j2)) {
            j2 = o40.j("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(j2, System.currentTimeMillis()).apply();
        kofVar.f.add(mkfVar);
        kofVar.e.post(kofVar.d);
    }

    public static mkf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return mkf.b;
            case 1:
                return mkf.c;
            case 2:
                return mkf.d;
            case 3:
                return mkf.e;
            case 4:
                return mkf.f;
            case 5:
                return mkf.h;
            case 6:
                return mkf.n;
            case 7:
                return mkf.r;
            case 8:
                return mkf.s;
            case 9:
                return mkf.w;
            case 10:
                return mkf.x;
            case 11:
                return mkf.y;
            case 12:
                return mkf.E;
            case 13:
                return mkf.F;
            case 14:
                return mkf.G;
            case 15:
                return mkf.H;
            case 16:
                return mkf.I;
            case 17:
                return mkf.J;
            case 18:
                return mkf.K;
            case 19:
                return mkf.L;
            case 20:
                return mkf.M;
            case 21:
                return mkf.N;
            case 22:
                return mkf.O;
            case 23:
                return mkf.P;
            case 24:
                return mkf.Q;
            case 25:
                return mkf.R;
            case 26:
                return mkf.S;
            case 27:
                return mkf.T;
            case 28:
                return mkf.U;
            case 29:
                return mkf.V;
            case xw7.S /* 30 */:
                return mkf.W;
            case 31:
                return mkf.X;
            case 32:
                return mkf.Y;
            case 33:
                return mkf.Z;
            case 34:
                return mkf.a0;
            case 35:
                return mkf.b0;
            case 36:
                return mkf.c0;
            case 37:
                return mkf.d0;
            case 38:
                return mkf.e0;
            case 39:
                return mkf.f0;
            case 40:
                return mkf.g0;
            case 41:
                return mkf.h0;
            case 42:
                return mkf.i0;
            case 43:
                return mkf.j0;
            case 44:
                return mkf.k0;
            case 45:
                return mkf.l0;
            case 46:
                return mkf.m0;
            case 47:
                return mkf.n0;
            case 48:
                return mkf.o0;
            case 49:
                return mkf.p0;
            case 50:
                return mkf.q0;
            case xw7.n0 /* 51 */:
                return mkf.r0;
            case xw7.o0 /* 52 */:
                return mkf.s0;
            case xw7.p0 /* 53 */:
                return mkf.t0;
            case xw7.q0 /* 54 */:
                return mkf.u0;
            case xw7.r0 /* 55 */:
                return mkf.v0;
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
