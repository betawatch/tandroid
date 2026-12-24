// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class lof {
    public static final ql6 i = new ql6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static lof k;
    public final jpe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final yj9 e = new yj9(Looper.getMainLooper(), (byte) 3);
    public final uvd d = new uvd(this, (byte) 4);

    public lof(SharedPreferences sharedPreferences, jpe jpeVar, String str) {
        this.b = sharedPreferences;
        this.a = jpeVar;
        this.c = str;
    }

    public static void a(nkf nkfVar) {
        lof lofVar;
        if (!jpe.j || (lofVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = lofVar.b;
        String num = Integer.toString(nkfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String j2 = o40.j("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(j2)) {
            j2 = o40.j("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(j2, System.currentTimeMillis()).apply();
        lofVar.f.add(nkfVar);
        lofVar.e.post(lofVar.d);
    }

    public static nkf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return nkf.b;
            case 1:
                return nkf.c;
            case 2:
                return nkf.d;
            case 3:
                return nkf.e;
            case 4:
                return nkf.f;
            case 5:
                return nkf.h;
            case 6:
                return nkf.n;
            case 7:
                return nkf.r;
            case 8:
                return nkf.s;
            case 9:
                return nkf.w;
            case 10:
                return nkf.x;
            case 11:
                return nkf.y;
            case 12:
                return nkf.E;
            case 13:
                return nkf.F;
            case 14:
                return nkf.G;
            case 15:
                return nkf.H;
            case 16:
                return nkf.I;
            case 17:
                return nkf.J;
            case 18:
                return nkf.K;
            case 19:
                return nkf.L;
            case 20:
                return nkf.M;
            case 21:
                return nkf.N;
            case 22:
                return nkf.O;
            case 23:
                return nkf.P;
            case 24:
                return nkf.Q;
            case 25:
                return nkf.R;
            case 26:
                return nkf.S;
            case 27:
                return nkf.T;
            case 28:
                return nkf.U;
            case 29:
                return nkf.V;
            case xw7.S /* 30 */:
                return nkf.W;
            case 31:
                return nkf.X;
            case 32:
                return nkf.Y;
            case 33:
                return nkf.Z;
            case 34:
                return nkf.a0;
            case 35:
                return nkf.b0;
            case 36:
                return nkf.c0;
            case 37:
                return nkf.d0;
            case 38:
                return nkf.e0;
            case 39:
                return nkf.f0;
            case 40:
                return nkf.g0;
            case 41:
                return nkf.h0;
            case 42:
                return nkf.i0;
            case 43:
                return nkf.j0;
            case 44:
                return nkf.k0;
            case 45:
                return nkf.l0;
            case 46:
                return nkf.m0;
            case 47:
                return nkf.n0;
            case 48:
                return nkf.o0;
            case 49:
                return nkf.p0;
            case 50:
                return nkf.q0;
            case xw7.n0 /* 51 */:
                return nkf.r0;
            case xw7.o0 /* 52 */:
                return nkf.s0;
            case xw7.p0 /* 53 */:
                return nkf.t0;
            case xw7.q0 /* 54 */:
                return nkf.u0;
            case xw7.r0 /* 55 */:
                return nkf.v0;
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
