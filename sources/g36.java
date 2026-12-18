// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g36 {
    public final /* synthetic */ byte a;

    public /* synthetic */ g36(byte b) {
        this.a = b;
    }

    public final oa5 a(Context context, Looper looper, wk4 wk4Var, Object obj, wa5 wa5Var, xa5 xa5Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = wk4Var.f;
                Integer num = (Integer) wk4Var.h;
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
                return new f2b(context, looper, wk4Var, bundle, wa5Var, xa5Var);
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
                        wk4Var.getClass();
                        ((xo) obj).getClass();
                        return new gx5(v18.W5, wk4Var, wa5Var, xa5Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        wk4Var.getClass();
                        ((xo) obj).getClass();
                        return new qqd(429, wk4Var, wa5Var, xa5Var, context, looper);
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
                        return new wtd(v18.e5, wk4Var, wa5Var, xa5Var, context, looper);
                    case 5:
                        return new vrd(449, wk4Var, wa5Var, xa5Var, context, looper);
                    case 6:
                        return new rtd(context, looper, wk4Var, (q2c) obj, wa5Var, xa5Var);
                    case 8:
                        return new bud(wk4Var, wa5Var, xa5Var, context, looper);
                    case 11:
                        return new a7g(v18.J1, wk4Var, wa5Var, xa5Var, context, looper);
                    case 14:
                        return new rde(wk4Var, wa5Var, xa5Var, context, looper);
                    case 15:
                        return new pwd(19, wk4Var, wa5Var, xa5Var, context, looper);
                    case 17:
                        return new bde(457, wk4Var, wa5Var, xa5Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        wk4Var.getClass();
                        ((xo) obj).getClass();
                        return new zpf(380, wk4Var, wa5Var, xa5Var, context, looper);
                }
            case 7:
                return new iud(context, looper, wk4Var, (hud) obj, wa5Var, xa5Var);
            case 9:
                return new jud(context, looper, wk4Var, (GoogleSignInOptions) obj, wa5Var, xa5Var);
            case 10:
                return new adf(40, wk4Var, wa5Var, xa5Var, context, looper);
            case 12:
                s9d s9dVar = (s9d) obj;
                if (s9dVar == null) {
                    s9dVar = new s9d(new q10());
                }
                return new ewd(s9dVar.a, wk4Var, wa5Var, xa5Var, context, looper);
            case 13:
                lf1 lf1Var = (lf1) obj;
                mif.i(lf1Var, "Setting the API options is required.");
                return new l7g(context, looper, wk4Var, lf1Var.a, lf1Var.c, lf1Var.d, wa5Var, xa5Var);
            case 16:
                lf1 lf1Var2 = (lf1) obj;
                mif.i(lf1Var2, "Setting the API options is required.");
                return new y6g(context, looper, wk4Var, lf1Var2.a, lf1Var2.b, lf1Var2.c, wa5Var, xa5Var);
            case 18:
                return new kaf(wk4Var, wa5Var, xa5Var, context, looper);
            case 20:
                return new fvf(v18.q2, wk4Var, wa5Var, xa5Var, context, looper);
            case 21:
                return new uwd(wk4Var, wa5Var, xa5Var, context, looper);
            case 22:
                return new pxf(v18.d2, wk4Var, wa5Var, xa5Var, context, looper);
        }
    }
}
