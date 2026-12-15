// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class alf {
    public static final cl6 i = new cl6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static alf k;
    public final zle a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final bi9 e = new bi9(Looper.getMainLooper(), (byte) 3);
    public final v3e d = new v3e(this, (byte) 3);

    public alf(SharedPreferences sharedPreferences, zle zleVar, String str) {
        this.b = sharedPreferences;
        this.a = zleVar;
        this.c = str;
    }

    public static void a(chf chfVar) {
        alf alfVar;
        if (!zle.j || (alfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = alfVar.b;
        String num = Integer.toString(chfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String j2 = o40.j("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(j2)) {
            j2 = o40.j("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(j2, System.currentTimeMillis()).apply();
        alfVar.f.add(chfVar);
        alfVar.e.post(alfVar.d);
    }

    public static chf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return chf.b;
            case 1:
                return chf.c;
            case 2:
                return chf.d;
            case 3:
                return chf.e;
            case 4:
                return chf.f;
            case 5:
                return chf.h;
            case 6:
                return chf.n;
            case 7:
                return chf.r;
            case 8:
                return chf.s;
            case 9:
                return chf.w;
            case 10:
                return chf.x;
            case 11:
                return chf.y;
            case 12:
                return chf.E;
            case 13:
                return chf.F;
            case 14:
                return chf.G;
            case 15:
                return chf.H;
            case 16:
                return chf.I;
            case 17:
                return chf.J;
            case 18:
                return chf.K;
            case 19:
                return chf.L;
            case 20:
                return chf.M;
            case 21:
                return chf.N;
            case 22:
                return chf.O;
            case 23:
                return chf.P;
            case 24:
                return chf.Q;
            case 25:
                return chf.R;
            case 26:
                return chf.S;
            case 27:
                return chf.T;
            case 28:
                return chf.U;
            case 29:
                return chf.V;
            case sv7.S /* 30 */:
                return chf.W;
            case 31:
                return chf.X;
            case 32:
                return chf.Y;
            case 33:
                return chf.Z;
            case 34:
                return chf.a0;
            case 35:
                return chf.b0;
            case 36:
                return chf.c0;
            case 37:
                return chf.d0;
            case 38:
                return chf.e0;
            case 39:
                return chf.f0;
            case 40:
                return chf.g0;
            case 41:
                return chf.h0;
            case 42:
                return chf.i0;
            case 43:
                return chf.j0;
            case 44:
                return chf.k0;
            case 45:
                return chf.l0;
            case 46:
                return chf.m0;
            case 47:
                return chf.n0;
            case 48:
                return chf.o0;
            case 49:
                return chf.p0;
            case 50:
                return chf.q0;
            case sv7.n0 /* 51 */:
                return chf.r0;
            case sv7.o0 /* 52 */:
                return chf.s0;
            case sv7.p0 /* 53 */:
                return chf.t0;
            case sv7.q0 /* 54 */:
                return chf.u0;
            case sv7.r0 /* 55 */:
                return chf.v0;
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
