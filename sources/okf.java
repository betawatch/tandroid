// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class okf {
    public static final zk6 i = new zk6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static okf k;
    public final nle a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final xh9 e = new xh9(Looper.getMainLooper(), (byte) 3);
    public final j3e d = new j3e(this, (byte) 2);

    public okf(SharedPreferences sharedPreferences, nle nleVar, String str) {
        this.b = sharedPreferences;
        this.a = nleVar;
        this.c = str;
    }

    public static void a(qgf qgfVar) {
        okf okfVar;
        if (!nle.j || (okfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = okfVar.b;
        String num = Integer.toString(qgfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String j2 = o40.j("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(j2)) {
            j2 = o40.j("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(j2, System.currentTimeMillis()).apply();
        okfVar.f.add(qgfVar);
        okfVar.e.post(okfVar.d);
    }

    public static qgf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return qgf.b;
            case 1:
                return qgf.c;
            case 2:
                return qgf.d;
            case 3:
                return qgf.e;
            case 4:
                return qgf.f;
            case 5:
                return qgf.h;
            case 6:
                return qgf.n;
            case 7:
                return qgf.r;
            case 8:
                return qgf.s;
            case 9:
                return qgf.w;
            case 10:
                return qgf.x;
            case 11:
                return qgf.y;
            case 12:
                return qgf.E;
            case 13:
                return qgf.F;
            case 14:
                return qgf.G;
            case 15:
                return qgf.H;
            case 16:
                return qgf.I;
            case 17:
                return qgf.J;
            case 18:
                return qgf.K;
            case 19:
                return qgf.L;
            case 20:
                return qgf.M;
            case 21:
                return qgf.N;
            case 22:
                return qgf.O;
            case 23:
                return qgf.P;
            case 24:
                return qgf.Q;
            case 25:
                return qgf.R;
            case 26:
                return qgf.S;
            case 27:
                return qgf.T;
            case 28:
                return qgf.U;
            case 29:
                return qgf.V;
            case ov7.S /* 30 */:
                return qgf.W;
            case 31:
                return qgf.X;
            case 32:
                return qgf.Y;
            case 33:
                return qgf.Z;
            case 34:
                return qgf.a0;
            case 35:
                return qgf.b0;
            case 36:
                return qgf.c0;
            case 37:
                return qgf.d0;
            case 38:
                return qgf.e0;
            case 39:
                return qgf.f0;
            case 40:
                return qgf.g0;
            case 41:
                return qgf.h0;
            case 42:
                return qgf.i0;
            case 43:
                return qgf.j0;
            case 44:
                return qgf.k0;
            case 45:
                return qgf.l0;
            case 46:
                return qgf.m0;
            case 47:
                return qgf.n0;
            case 48:
                return qgf.o0;
            case 49:
                return qgf.p0;
            case 50:
                return qgf.q0;
            case ov7.n0 /* 51 */:
                return qgf.r0;
            case ov7.o0 /* 52 */:
                return qgf.s0;
            case ov7.p0 /* 53 */:
                return qgf.t0;
            case ov7.q0 /* 54 */:
                return qgf.u0;
            case ov7.r0 /* 55 */:
                return qgf.v0;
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
