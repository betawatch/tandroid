// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k7i {
    public static final el6 i = new el6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static k7i k;
    public final j8h a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final gh9 e = new gh9(Looper.getMainLooper(), (byte) 3);
    public final u5g d = new u5g((Object) this, (byte) 8);

    public k7i(SharedPreferences sharedPreferences, j8h j8hVar, String str) {
        this.b = sharedPreferences;
        this.a = j8hVar;
        this.c = str;
    }

    public static void a(m3i m3iVar) {
        k7i k7iVar;
        if (!j8h.j || (k7iVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = k7iVar.b;
        String num = Integer.toString(m3iVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = h50.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = h50.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        k7iVar.f.add(m3iVar);
        k7iVar.e.post(k7iVar.d);
    }

    public static m3i b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return m3i.b;
            case 1:
                return m3i.c;
            case 2:
                return m3i.d;
            case 3:
                return m3i.e;
            case 4:
                return m3i.f;
            case 5:
                return m3i.h;
            case 6:
                return m3i.n;
            case 7:
                return m3i.r;
            case 8:
                return m3i.s;
            case 9:
                return m3i.w;
            case 10:
                return m3i.x;
            case 11:
                return m3i.y;
            case 12:
                return m3i.H;
            case 13:
                return m3i.I;
            case 14:
                return m3i.J;
            case 15:
                return m3i.K;
            case 16:
                return m3i.L;
            case 17:
                return m3i.M;
            case 18:
                return m3i.N;
            case 19:
                return m3i.O;
            case 20:
                return m3i.P;
            case 21:
                return m3i.Q;
            case 22:
                return m3i.R;
            case 23:
                return m3i.S;
            case 24:
                return m3i.T;
            case 25:
                return m3i.U;
            case 26:
                return m3i.V;
            case 27:
                return m3i.W;
            case 28:
                return m3i.X;
            case 29:
                return m3i.Y;
            case yv7.S /* 30 */:
                return m3i.Z;
            case 31:
                return m3i.a0;
            case 32:
                return m3i.b0;
            case 33:
                return m3i.c0;
            case 34:
                return m3i.d0;
            case 35:
                return m3i.e0;
            case 36:
                return m3i.f0;
            case 37:
                return m3i.g0;
            case 38:
                return m3i.h0;
            case 39:
                return m3i.i0;
            case 40:
                return m3i.j0;
            case 41:
                return m3i.k0;
            case 42:
                return m3i.l0;
            case 43:
                return m3i.m0;
            case 44:
                return m3i.n0;
            case 45:
                return m3i.o0;
            case 46:
                return m3i.p0;
            case 47:
                return m3i.q0;
            case 48:
                return m3i.r0;
            case 49:
                return m3i.s0;
            case 50:
                return m3i.t0;
            case yv7.n0 /* 51 */:
                return m3i.u0;
            case yv7.o0 /* 52 */:
                return m3i.v0;
            case yv7.p0 /* 53 */:
                return m3i.w0;
            case yv7.q0 /* 54 */:
                return m3i.x0;
            case yv7.r0 /* 55 */:
                return m3i.y0;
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
