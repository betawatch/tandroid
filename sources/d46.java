// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d46 {
    public final /* synthetic */ byte a;

    public /* synthetic */ d46(byte b) {
        this.a = b;
    }

    public final rb5 a(Context context, Looper looper, sl4 sl4Var, Object obj, xb5 xb5Var, yb5 yb5Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = sl4Var.f;
                Integer num = (Integer) sl4Var.h;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new m2b(context, looper, sl4Var, bundle, xb5Var, yb5Var);
            case 3:
                obj.getClass();
                throw new ClassCastException();
            case 4:
            case 5:
            case 6:
            case 8:
            case 11:
            case 14:
            case 15:
            case 17:
            case 19:
            default:
                switch (b) {
                    case 0:
                        context.getClass();
                        looper.getClass();
                        sl4Var.getClass();
                        ((vp) obj).getClass();
                        return new cy5(q28.W5, sl4Var, xb5Var, yb5Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        sl4Var.getClass();
                        ((vp) obj).getClass();
                        return new vaf(429, sl4Var, xb5Var, yb5Var, context, looper);
                    case 2:
                    case 3:
                    case 7:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 16:
                    case 18:
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                    case 4:
                        return new aef(q28.e5, sl4Var, xb5Var, yb5Var, context, looper);
                    case 5:
                        return new zbf(449, sl4Var, xb5Var, yb5Var, context, looper);
                    case 6:
                        return new vdf(context, looper, sl4Var, (nmd) obj, xb5Var, yb5Var);
                    case 8:
                        return new gef(sl4Var, xb5Var, yb5Var, context, looper);
                    case 11:
                        return new erh(q28.J1, sl4Var, xb5Var, yb5Var, context, looper);
                    case 14:
                        return new zxf(sl4Var, xb5Var, yb5Var, context, looper);
                    case 15:
                        return new vgf(19, sl4Var, xb5Var, yb5Var, context, looper);
                    case 17:
                        return new jxf(457, sl4Var, xb5Var, yb5Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        sl4Var.getClass();
                        ((vp) obj).getClass();
                        return new dah(380, sl4Var, xb5Var, yb5Var, context, looper);
                }
            case 7:
                return new nef(context, looper, sl4Var, (mef) obj, xb5Var, yb5Var);
            case 9:
                return new oef(context, looper, sl4Var, (GoogleSignInOptions) obj, xb5Var, yb5Var);
            case 10:
                return new exg(40, sl4Var, xb5Var, yb5Var, context, looper);
            case 12:
                xte xteVar = (xte) obj;
                if (xteVar == null) {
                    xteVar = new xte(new o20());
                }
                return new kgf(xteVar.a, sl4Var, xb5Var, yb5Var, context, looper);
            case 13:
                eg1 eg1Var = (eg1) obj;
                t2h.i(eg1Var, "Setting the API options is required.");
                return new prh(context, looper, sl4Var, eg1Var.a, eg1Var.c, eg1Var.d, xb5Var, yb5Var);
            case 16:
                eg1 eg1Var2 = (eg1) obj;
                t2h.i(eg1Var2, "Setting the API options is required.");
                return new crh(context, looper, sl4Var, eg1Var2.a, eg1Var2.b, eg1Var2.c, xb5Var, yb5Var);
            case 18:
                return new oug(sl4Var, xb5Var, yb5Var, context, looper);
            case 20:
                return new jfh(q28.q2, sl4Var, xb5Var, yb5Var, context, looper);
            case 21:
                return new ahf(sl4Var, xb5Var, yb5Var, context, looper);
            case 22:
                return new thh(q28.d2, sl4Var, xb5Var, yb5Var, context, looper);
        }
    }
}
