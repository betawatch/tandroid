// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qff {
    public static final ph6 i = new ph6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static qff k;
    public final pge a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final ud9 e = new ud9(Looper.getMainLooper(), (byte) 3);
    public final zmd d = new zmd(this, (byte) 4);

    public qff(SharedPreferences sharedPreferences, pge pgeVar, String str) {
        this.b = sharedPreferences;
        this.a = pgeVar;
        this.c = str;
    }

    public static void a(sbf sbfVar) {
        qff qffVar;
        if (!pge.j || (qffVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = qffVar.b;
        String num = Integer.toString(sbfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = m00.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = m00.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        qffVar.f.add(sbfVar);
        qffVar.e.post(qffVar.d);
    }

    public static sbf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return sbf.b;
            case 1:
                return sbf.c;
            case 2:
                return sbf.d;
            case 3:
                return sbf.e;
            case 4:
                return sbf.f;
            case 5:
                return sbf.h;
            case 6:
                return sbf.n;
            case 7:
                return sbf.r;
            case 8:
                return sbf.s;
            case 9:
                return sbf.w;
            case 10:
                return sbf.x;
            case 11:
                return sbf.y;
            case 12:
                return sbf.E;
            case 13:
                return sbf.F;
            case 14:
                return sbf.G;
            case 15:
                return sbf.H;
            case 16:
                return sbf.I;
            case 17:
                return sbf.J;
            case 18:
                return sbf.K;
            case 19:
                return sbf.L;
            case 20:
                return sbf.M;
            case 21:
                return sbf.N;
            case 22:
                return sbf.O;
            case 23:
                return sbf.P;
            case 24:
                return sbf.Q;
            case 25:
                return sbf.R;
            case 26:
                return sbf.S;
            case 27:
                return sbf.T;
            case 28:
                return sbf.U;
            case 29:
                return sbf.V;
            case nr7.S /* 30 */:
                return sbf.W;
            case 31:
                return sbf.X;
            case 32:
                return sbf.Y;
            case 33:
                return sbf.Z;
            case 34:
                return sbf.a0;
            case 35:
                return sbf.b0;
            case 36:
                return sbf.c0;
            case 37:
                return sbf.d0;
            case 38:
                return sbf.e0;
            case 39:
                return sbf.f0;
            case 40:
                return sbf.g0;
            case 41:
                return sbf.h0;
            case 42:
                return sbf.i0;
            case 43:
                return sbf.j0;
            case 44:
                return sbf.k0;
            case 45:
                return sbf.l0;
            case 46:
                return sbf.m0;
            case 47:
                return sbf.n0;
            case 48:
                return sbf.o0;
            case 49:
                return sbf.p0;
            case 50:
                return sbf.q0;
            case nr7.n0 /* 51 */:
                return sbf.r0;
            case nr7.o0 /* 52 */:
                return sbf.s0;
            case nr7.p0 /* 53 */:
                return sbf.t0;
            case nr7.q0 /* 54 */:
                return sbf.u0;
            case nr7.r0 /* 55 */:
                return sbf.v0;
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
