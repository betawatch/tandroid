// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ejf {
    public static final ek6 i = new ek6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static ejf k;
    public final bke a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final eh9 e = new eh9(Looper.getMainLooper(), (byte) 3);
    public final y1e d = new y1e(this, (byte) 3);

    public ejf(SharedPreferences sharedPreferences, bke bkeVar, String str) {
        this.b = sharedPreferences;
        this.a = bkeVar;
        this.c = str;
    }

    public static void a(gff gffVar) {
        ejf ejfVar;
        if (!bke.j || (ejfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = ejfVar.b;
        String num = Integer.toString(gffVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = k10.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = k10.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        ejfVar.f.add(gffVar);
        ejfVar.e.post(ejfVar.d);
    }

    public static gff b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return gff.b;
            case 1:
                return gff.c;
            case 2:
                return gff.d;
            case 3:
                return gff.e;
            case 4:
                return gff.f;
            case 5:
                return gff.h;
            case 6:
                return gff.n;
            case 7:
                return gff.r;
            case 8:
                return gff.s;
            case 9:
                return gff.w;
            case 10:
                return gff.x;
            case 11:
                return gff.y;
            case 12:
                return gff.E;
            case 13:
                return gff.F;
            case 14:
                return gff.G;
            case 15:
                return gff.H;
            case 16:
                return gff.I;
            case 17:
                return gff.J;
            case 18:
                return gff.K;
            case 19:
                return gff.L;
            case 20:
                return gff.M;
            case 21:
                return gff.N;
            case 22:
                return gff.O;
            case 23:
                return gff.P;
            case 24:
                return gff.Q;
            case 25:
                return gff.R;
            case 26:
                return gff.S;
            case 27:
                return gff.T;
            case 28:
                return gff.U;
            case 29:
                return gff.V;
            case dv7.S /* 30 */:
                return gff.W;
            case 31:
                return gff.X;
            case 32:
                return gff.Y;
            case 33:
                return gff.Z;
            case 34:
                return gff.a0;
            case 35:
                return gff.b0;
            case 36:
                return gff.c0;
            case 37:
                return gff.d0;
            case 38:
                return gff.e0;
            case 39:
                return gff.f0;
            case 40:
                return gff.g0;
            case 41:
                return gff.h0;
            case 42:
                return gff.i0;
            case 43:
                return gff.j0;
            case 44:
                return gff.k0;
            case 45:
                return gff.l0;
            case 46:
                return gff.m0;
            case 47:
                return gff.n0;
            case 48:
                return gff.o0;
            case 49:
                return gff.p0;
            case 50:
                return gff.q0;
            case dv7.n0 /* 51 */:
                return gff.r0;
            case dv7.o0 /* 52 */:
                return gff.s0;
            case dv7.p0 /* 53 */:
                return gff.t0;
            case dv7.q0 /* 54 */:
                return gff.u0;
            case dv7.r0 /* 55 */:
                return gff.v0;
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
