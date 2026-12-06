// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lif {
    public static final zi6 i = new zi6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static lif k;
    public final jje a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final ag9 e = new ag9(Looper.getMainLooper(), (byte) 3);
    public final f1e d = new f1e(this, (byte) 3);

    public lif(SharedPreferences sharedPreferences, jje jjeVar, String str) {
        this.b = sharedPreferences;
        this.a = jjeVar;
        this.c = str;
    }

    public static void a(nef nefVar) {
        lif lifVar;
        if (!jje.j || (lifVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = lifVar.b;
        String num = Integer.toString(nefVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = f10.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = f10.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        lifVar.f.add(nefVar);
        lifVar.e.post(lifVar.d);
    }

    public static nef b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return nef.b;
            case 1:
                return nef.c;
            case 2:
                return nef.d;
            case 3:
                return nef.e;
            case 4:
                return nef.f;
            case 5:
                return nef.h;
            case 6:
                return nef.n;
            case 7:
                return nef.r;
            case 8:
                return nef.s;
            case 9:
                return nef.w;
            case 10:
                return nef.x;
            case 11:
                return nef.y;
            case 12:
                return nef.E;
            case 13:
                return nef.F;
            case 14:
                return nef.G;
            case 15:
                return nef.H;
            case 16:
                return nef.I;
            case 17:
                return nef.J;
            case 18:
                return nef.K;
            case 19:
                return nef.L;
            case 20:
                return nef.M;
            case 21:
                return nef.N;
            case 22:
                return nef.O;
            case 23:
                return nef.P;
            case 24:
                return nef.Q;
            case 25:
                return nef.R;
            case 26:
                return nef.S;
            case 27:
                return nef.T;
            case 28:
                return nef.U;
            case 29:
                return nef.V;
            case yt7.S /* 30 */:
                return nef.W;
            case 31:
                return nef.X;
            case 32:
                return nef.Y;
            case 33:
                return nef.Z;
            case 34:
                return nef.a0;
            case 35:
                return nef.b0;
            case 36:
                return nef.c0;
            case 37:
                return nef.d0;
            case 38:
                return nef.e0;
            case 39:
                return nef.f0;
            case 40:
                return nef.g0;
            case 41:
                return nef.h0;
            case 42:
                return nef.i0;
            case 43:
                return nef.j0;
            case 44:
                return nef.k0;
            case 45:
                return nef.l0;
            case 46:
                return nef.m0;
            case 47:
                return nef.n0;
            case 48:
                return nef.o0;
            case 49:
                return nef.p0;
            case 50:
                return nef.q0;
            case yt7.n0 /* 51 */:
                return nef.r0;
            case yt7.o0 /* 52 */:
                return nef.s0;
            case yt7.p0 /* 53 */:
                return nef.t0;
            case yt7.q0 /* 54 */:
                return nef.u0;
            case yt7.r0 /* 55 */:
                return nef.v0;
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
