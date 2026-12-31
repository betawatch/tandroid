// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qii {
    public static final ii6 i = new ii6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static qii k;
    public final rjh a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final od9 e = new od9(Looper.getMainLooper(), (byte) 3);
    public final cgg d = new cgg(this, (byte) 10);

    public qii(SharedPreferences sharedPreferences, rjh rjhVar, String str) {
        this.b = sharedPreferences;
        this.a = rjhVar;
        this.c = str;
    }

    public static void a(sei seiVar) {
        qii qiiVar;
        if (!rjh.j || (qiiVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = qiiVar.b;
        String num = Integer.toString(seiVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = c50.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = c50.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        qiiVar.f.add(seiVar);
        qiiVar.e.post(qiiVar.d);
    }

    public static sei b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return sei.b;
            case 1:
                return sei.c;
            case 2:
                return sei.d;
            case 3:
                return sei.e;
            case 4:
                return sei.f;
            case 5:
                return sei.h;
            case 6:
                return sei.n;
            case 7:
                return sei.r;
            case 8:
                return sei.s;
            case 9:
                return sei.w;
            case 10:
                return sei.x;
            case 11:
                return sei.y;
            case 12:
                return sei.H;
            case 13:
                return sei.I;
            case 14:
                return sei.J;
            case 15:
                return sei.K;
            case 16:
                return sei.L;
            case 17:
                return sei.M;
            case 18:
                return sei.N;
            case 19:
                return sei.O;
            case 20:
                return sei.P;
            case 21:
                return sei.Q;
            case 22:
                return sei.R;
            case 23:
                return sei.S;
            case 24:
                return sei.T;
            case 25:
                return sei.U;
            case 26:
                return sei.V;
            case 27:
                return sei.W;
            case 28:
                return sei.X;
            case 29:
                return sei.Y;
            case ws7.S /* 30 */:
                return sei.Z;
            case 31:
                return sei.a0;
            case 32:
                return sei.b0;
            case 33:
                return sei.c0;
            case 34:
                return sei.d0;
            case 35:
                return sei.e0;
            case 36:
                return sei.f0;
            case 37:
                return sei.g0;
            case 38:
                return sei.h0;
            case 39:
                return sei.i0;
            case 40:
                return sei.j0;
            case 41:
                return sei.k0;
            case 42:
                return sei.l0;
            case 43:
                return sei.m0;
            case 44:
                return sei.n0;
            case 45:
                return sei.o0;
            case 46:
                return sei.p0;
            case 47:
                return sei.q0;
            case 48:
                return sei.r0;
            case 49:
                return sei.s0;
            case 50:
                return sei.t0;
            case ws7.n0 /* 51 */:
                return sei.u0;
            case ws7.o0 /* 52 */:
                return sei.v0;
            case ws7.p0 /* 53 */:
                return sei.w0;
            case ws7.q0 /* 54 */:
                return sei.x0;
            case ws7.r0 /* 55 */:
                return sei.y0;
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
