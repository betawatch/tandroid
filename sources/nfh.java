// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nfh {
    public static final jr6 i = new jr6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static nfh k;
    public final mgg a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final mp9 e = new mp9(Looper.getMainLooper(), (byte) 3);
    public final xmf d = new xmf(this, (byte) 4);

    public nfh(SharedPreferences sharedPreferences, mgg mggVar, String str) {
        this.b = sharedPreferences;
        this.a = mggVar;
        this.c = str;
    }

    public static void a(pbh pbhVar) {
        nfh nfhVar;
        if (!mgg.j || (nfhVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = nfhVar.b;
        String num = Integer.toString(pbhVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = w50.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = w50.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        nfhVar.f.add(pbhVar);
        nfhVar.e.post(nfhVar.d);
    }

    public static pbh b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return pbh.b;
            case 1:
                return pbh.c;
            case 2:
                return pbh.d;
            case 3:
                return pbh.e;
            case 4:
                return pbh.f;
            case 5:
                return pbh.h;
            case 6:
                return pbh.n;
            case 7:
                return pbh.r;
            case 8:
                return pbh.s;
            case 9:
                return pbh.w;
            case 10:
                return pbh.x;
            case 11:
                return pbh.y;
            case 12:
                return pbh.H;
            case 13:
                return pbh.I;
            case 14:
                return pbh.J;
            case 15:
                return pbh.K;
            case 16:
                return pbh.L;
            case 17:
                return pbh.M;
            case 18:
                return pbh.N;
            case 19:
                return pbh.O;
            case 20:
                return pbh.P;
            case 21:
                return pbh.Q;
            case 22:
                return pbh.R;
            case 23:
                return pbh.S;
            case 24:
                return pbh.T;
            case 25:
                return pbh.U;
            case 26:
                return pbh.V;
            case 27:
                return pbh.W;
            case 28:
                return pbh.X;
            case 29:
                return pbh.Y;
            case q28.S /* 30 */:
                return pbh.Z;
            case 31:
                return pbh.a0;
            case 32:
                return pbh.b0;
            case 33:
                return pbh.c0;
            case 34:
                return pbh.d0;
            case 35:
                return pbh.e0;
            case 36:
                return pbh.f0;
            case 37:
                return pbh.g0;
            case 38:
                return pbh.h0;
            case 39:
                return pbh.i0;
            case 40:
                return pbh.j0;
            case 41:
                return pbh.k0;
            case 42:
                return pbh.l0;
            case 43:
                return pbh.m0;
            case 44:
                return pbh.n0;
            case 45:
                return pbh.o0;
            case 46:
                return pbh.p0;
            case 47:
                return pbh.q0;
            case 48:
                return pbh.r0;
            case 49:
                return pbh.s0;
            case 50:
                return pbh.t0;
            case q28.n0 /* 51 */:
                return pbh.u0;
            case q28.o0 /* 52 */:
                return pbh.v0;
            case q28.p0 /* 53 */:
                return pbh.w0;
            case q28.q0 /* 54 */:
                return pbh.x0;
            case q28.r0 /* 55 */:
                return pbh.y0;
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
