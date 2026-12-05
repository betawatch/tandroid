// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fif {
    public static final ui6 i = new ui6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static fif k;
    public final dje a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final qf9 e = new qf9(Looper.getMainLooper(), (byte) 3);
    public final ppd d = new ppd(this, (byte) 4);

    public fif(SharedPreferences sharedPreferences, dje djeVar, String str) {
        this.b = sharedPreferences;
        this.a = djeVar;
        this.c = str;
    }

    public static void a(hef hefVar) {
        fif fifVar;
        if (!dje.j || (fifVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = fifVar.b;
        String num = Integer.toString(hefVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = a10.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = a10.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        fifVar.f.add(hefVar);
        fifVar.e.post(fifVar.d);
    }

    public static hef b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return hef.b;
            case 1:
                return hef.c;
            case 2:
                return hef.d;
            case 3:
                return hef.e;
            case 4:
                return hef.f;
            case 5:
                return hef.h;
            case 6:
                return hef.n;
            case 7:
                return hef.r;
            case 8:
                return hef.s;
            case 9:
                return hef.w;
            case 10:
                return hef.x;
            case 11:
                return hef.y;
            case 12:
                return hef.E;
            case 13:
                return hef.F;
            case 14:
                return hef.G;
            case 15:
                return hef.H;
            case 16:
                return hef.I;
            case 17:
                return hef.J;
            case 18:
                return hef.K;
            case 19:
                return hef.L;
            case 20:
                return hef.M;
            case 21:
                return hef.N;
            case 22:
                return hef.O;
            case 23:
                return hef.P;
            case 24:
                return hef.Q;
            case 25:
                return hef.R;
            case 26:
                return hef.S;
            case 27:
                return hef.T;
            case 28:
                return hef.U;
            case 29:
                return hef.V;
            case rt7.S /* 30 */:
                return hef.W;
            case 31:
                return hef.X;
            case 32:
                return hef.Y;
            case 33:
                return hef.Z;
            case 34:
                return hef.a0;
            case 35:
                return hef.b0;
            case 36:
                return hef.c0;
            case 37:
                return hef.d0;
            case 38:
                return hef.e0;
            case 39:
                return hef.f0;
            case 40:
                return hef.g0;
            case 41:
                return hef.h0;
            case 42:
                return hef.i0;
            case 43:
                return hef.j0;
            case 44:
                return hef.k0;
            case 45:
                return hef.l0;
            case 46:
                return hef.m0;
            case 47:
                return hef.n0;
            case 48:
                return hef.o0;
            case 49:
                return hef.p0;
            case 50:
                return hef.q0;
            case rt7.n0 /* 51 */:
                return hef.r0;
            case rt7.o0 /* 52 */:
                return hef.s0;
            case rt7.p0 /* 53 */:
                return hef.t0;
            case rt7.q0 /* 54 */:
                return hef.u0;
            case rt7.r0 /* 55 */:
                return hef.v0;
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
