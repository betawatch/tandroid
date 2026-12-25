// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nwf {
    public static final pr6 i = new pr6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static nwf k;
    public final mxe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final rp9 e = new rp9(Looper.getMainLooper(), (byte) 3);
    public final w3e d = new w3e(this, (byte) 4);

    public nwf(SharedPreferences sharedPreferences, mxe mxeVar, String str) {
        this.b = sharedPreferences;
        this.a = mxeVar;
        this.c = str;
    }

    public static void a(osf osfVar) {
        nwf nwfVar;
        if (!mxe.j || (nwfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = nwfVar.b;
        String num = Integer.toString(osfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = y50.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = y50.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        nwfVar.f.add(osfVar);
        nwfVar.e.post(nwfVar.d);
    }

    public static osf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return osf.b;
            case 1:
                return osf.c;
            case 2:
                return osf.d;
            case 3:
                return osf.e;
            case 4:
                return osf.f;
            case 5:
                return osf.h;
            case 6:
                return osf.n;
            case 7:
                return osf.r;
            case 8:
                return osf.s;
            case 9:
                return osf.w;
            case 10:
                return osf.x;
            case 11:
                return osf.y;
            case 12:
                return osf.H;
            case 13:
                return osf.I;
            case 14:
                return osf.J;
            case 15:
                return osf.K;
            case 16:
                return osf.L;
            case 17:
                return osf.M;
            case 18:
                return osf.N;
            case 19:
                return osf.O;
            case 20:
                return osf.P;
            case 21:
                return osf.Q;
            case 22:
                return osf.R;
            case 23:
                return osf.S;
            case 24:
                return osf.T;
            case 25:
                return osf.U;
            case 26:
                return osf.V;
            case 27:
                return osf.W;
            case 28:
                return osf.X;
            case 29:
                return osf.Y;
            case v28.S /* 30 */:
                return osf.Z;
            case 31:
                return osf.a0;
            case 32:
                return osf.b0;
            case 33:
                return osf.c0;
            case 34:
                return osf.d0;
            case 35:
                return osf.e0;
            case 36:
                return osf.f0;
            case 37:
                return osf.g0;
            case 38:
                return osf.h0;
            case 39:
                return osf.i0;
            case 40:
                return osf.j0;
            case 41:
                return osf.k0;
            case 42:
                return osf.l0;
            case 43:
                return osf.m0;
            case 44:
                return osf.n0;
            case 45:
                return osf.o0;
            case 46:
                return osf.p0;
            case 47:
                return osf.q0;
            case 48:
                return osf.r0;
            case 49:
                return osf.s0;
            case 50:
                return osf.t0;
            case v28.n0 /* 51 */:
                return osf.u0;
            case v28.o0 /* 52 */:
                return osf.v0;
            case v28.p0 /* 53 */:
                return osf.w0;
            case v28.q0 /* 54 */:
                return osf.x0;
            case v28.r0 /* 55 */:
                return osf.y0;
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
