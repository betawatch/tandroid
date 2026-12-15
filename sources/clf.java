// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class clf {
    public static final el6 i = new el6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static clf k;
    public final bme a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final di9 e = new di9(Looper.getMainLooper(), (byte) 3);
    public final x3e d = new x3e(this, (byte) 3);

    public clf(SharedPreferences sharedPreferences, bme bmeVar, String str) {
        this.b = sharedPreferences;
        this.a = bmeVar;
        this.c = str;
    }

    public static void a(ehf ehfVar) {
        clf clfVar;
        if (!bme.j || (clfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = clfVar.b;
        String num = Integer.toString(ehfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String j2 = o40.j("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(j2)) {
            j2 = o40.j("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(j2, System.currentTimeMillis()).apply();
        clfVar.f.add(ehfVar);
        clfVar.e.post(clfVar.d);
    }

    public static ehf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return ehf.b;
            case 1:
                return ehf.c;
            case 2:
                return ehf.d;
            case 3:
                return ehf.e;
            case 4:
                return ehf.f;
            case 5:
                return ehf.h;
            case 6:
                return ehf.n;
            case 7:
                return ehf.r;
            case 8:
                return ehf.s;
            case 9:
                return ehf.w;
            case 10:
                return ehf.x;
            case 11:
                return ehf.y;
            case 12:
                return ehf.E;
            case 13:
                return ehf.F;
            case 14:
                return ehf.G;
            case 15:
                return ehf.H;
            case 16:
                return ehf.I;
            case 17:
                return ehf.J;
            case 18:
                return ehf.K;
            case 19:
                return ehf.L;
            case 20:
                return ehf.M;
            case 21:
                return ehf.N;
            case 22:
                return ehf.O;
            case 23:
                return ehf.P;
            case 24:
                return ehf.Q;
            case 25:
                return ehf.R;
            case 26:
                return ehf.S;
            case 27:
                return ehf.T;
            case 28:
                return ehf.U;
            case 29:
                return ehf.V;
            case uv7.S /* 30 */:
                return ehf.W;
            case 31:
                return ehf.X;
            case 32:
                return ehf.Y;
            case 33:
                return ehf.Z;
            case 34:
                return ehf.a0;
            case 35:
                return ehf.b0;
            case 36:
                return ehf.c0;
            case 37:
                return ehf.d0;
            case 38:
                return ehf.e0;
            case 39:
                return ehf.f0;
            case 40:
                return ehf.g0;
            case 41:
                return ehf.h0;
            case 42:
                return ehf.i0;
            case 43:
                return ehf.j0;
            case 44:
                return ehf.k0;
            case 45:
                return ehf.l0;
            case 46:
                return ehf.m0;
            case 47:
                return ehf.n0;
            case 48:
                return ehf.o0;
            case 49:
                return ehf.p0;
            case 50:
                return ehf.q0;
            case uv7.n0 /* 51 */:
                return ehf.r0;
            case uv7.o0 /* 52 */:
                return ehf.s0;
            case uv7.p0 /* 53 */:
                return ehf.t0;
            case uv7.q0 /* 54 */:
                return ehf.u0;
            case uv7.r0 /* 55 */:
                return ehf.v0;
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
