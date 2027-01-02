// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kii {
    public static final dg6 i = new dg6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static kii k;
    public final kjh a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final v99 e = new v99(Looper.getMainLooper(), (byte) 3);
    public final g9g d = new g9g(this, (byte) 14);

    public kii(SharedPreferences sharedPreferences, kjh kjhVar, String str) {
        this.b = sharedPreferences;
        this.a = kjhVar;
        this.c = str;
    }

    public static void a(mei meiVar) {
        kii kiiVar;
        if (!kjh.j || (kiiVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = kiiVar.b;
        String num = Integer.toString(meiVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = b50.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = b50.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        kiiVar.f.add(meiVar);
        kiiVar.e.post(kiiVar.d);
    }

    public static mei b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return mei.b;
            case 1:
                return mei.c;
            case 2:
                return mei.d;
            case 3:
                return mei.e;
            case 4:
                return mei.f;
            case 5:
                return mei.h;
            case 6:
                return mei.n;
            case 7:
                return mei.r;
            case 8:
                return mei.s;
            case 9:
                return mei.w;
            case 10:
                return mei.x;
            case 11:
                return mei.y;
            case 12:
                return mei.H;
            case 13:
                return mei.I;
            case 14:
                return mei.J;
            case 15:
                return mei.K;
            case 16:
                return mei.L;
            case 17:
                return mei.M;
            case 18:
                return mei.N;
            case 19:
                return mei.O;
            case 20:
                return mei.P;
            case 21:
                return mei.Q;
            case 22:
                return mei.R;
            case 23:
                return mei.S;
            case 24:
                return mei.T;
            case 25:
                return mei.U;
            case 26:
                return mei.V;
            case 27:
                return mei.W;
            case 28:
                return mei.X;
            case 29:
                return mei.Y;
            case jq7.S /* 30 */:
                return mei.Z;
            case 31:
                return mei.a0;
            case 32:
                return mei.b0;
            case 33:
                return mei.c0;
            case 34:
                return mei.d0;
            case 35:
                return mei.e0;
            case 36:
                return mei.f0;
            case 37:
                return mei.g0;
            case 38:
                return mei.h0;
            case 39:
                return mei.i0;
            case 40:
                return mei.j0;
            case 41:
                return mei.k0;
            case 42:
                return mei.l0;
            case 43:
                return mei.m0;
            case 44:
                return mei.n0;
            case 45:
                return mei.o0;
            case 46:
                return mei.p0;
            case 47:
                return mei.q0;
            case 48:
                return mei.r0;
            case 49:
                return mei.s0;
            case 50:
                return mei.t0;
            case jq7.n0 /* 51 */:
                return mei.u0;
            case jq7.o0 /* 52 */:
                return mei.v0;
            case jq7.p0 /* 53 */:
                return mei.w0;
            case jq7.q0 /* 54 */:
                return mei.x0;
            case jq7.r0 /* 55 */:
                return mei.y0;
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
