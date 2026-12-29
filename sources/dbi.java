// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dbi {
    public static final zl6 i = new zl6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static dbi k;
    public final dch a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final yi9 e = new yi9(Looper.getMainLooper(), (byte) 3);
    public final o9g d = new o9g((Object) this, (byte) 8);

    public dbi(SharedPreferences sharedPreferences, dch dchVar, String str) {
        this.b = sharedPreferences;
        this.a = dchVar;
        this.c = str;
    }

    public static void a(f7i f7iVar) {
        dbi dbiVar;
        if (!dch.j || (dbiVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = dbiVar.b;
        String num = Integer.toString(f7iVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = h50.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = h50.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        dbiVar.f.add(f7iVar);
        dbiVar.e.post(dbiVar.d);
    }

    public static f7i b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return f7i.b;
            case 1:
                return f7i.c;
            case 2:
                return f7i.d;
            case 3:
                return f7i.e;
            case 4:
                return f7i.f;
            case 5:
                return f7i.h;
            case 6:
                return f7i.n;
            case 7:
                return f7i.r;
            case 8:
                return f7i.s;
            case 9:
                return f7i.w;
            case 10:
                return f7i.x;
            case 11:
                return f7i.y;
            case 12:
                return f7i.H;
            case 13:
                return f7i.I;
            case 14:
                return f7i.J;
            case 15:
                return f7i.K;
            case 16:
                return f7i.L;
            case 17:
                return f7i.M;
            case 18:
                return f7i.N;
            case 19:
                return f7i.O;
            case 20:
                return f7i.P;
            case 21:
                return f7i.Q;
            case 22:
                return f7i.R;
            case 23:
                return f7i.S;
            case 24:
                return f7i.T;
            case 25:
                return f7i.U;
            case 26:
                return f7i.V;
            case 27:
                return f7i.W;
            case 28:
                return f7i.X;
            case 29:
                return f7i.Y;
            case ex7.S /* 30 */:
                return f7i.Z;
            case 31:
                return f7i.a0;
            case 32:
                return f7i.b0;
            case 33:
                return f7i.c0;
            case 34:
                return f7i.d0;
            case 35:
                return f7i.e0;
            case 36:
                return f7i.f0;
            case 37:
                return f7i.g0;
            case 38:
                return f7i.h0;
            case 39:
                return f7i.i0;
            case 40:
                return f7i.j0;
            case 41:
                return f7i.k0;
            case 42:
                return f7i.l0;
            case 43:
                return f7i.m0;
            case 44:
                return f7i.n0;
            case 45:
                return f7i.o0;
            case 46:
                return f7i.p0;
            case 47:
                return f7i.q0;
            case 48:
                return f7i.r0;
            case 49:
                return f7i.s0;
            case 50:
                return f7i.t0;
            case ex7.n0 /* 51 */:
                return f7i.u0;
            case ex7.o0 /* 52 */:
                return f7i.v0;
            case ex7.p0 /* 53 */:
                return f7i.w0;
            case ex7.q0 /* 54 */:
                return f7i.x0;
            case ex7.r0 /* 55 */:
                return f7i.y0;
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
