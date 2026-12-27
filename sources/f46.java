// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f46 {
    public final /* synthetic */ byte a;

    public /* synthetic */ f46(byte b) {
        this.a = b;
    }

    public final sb5 a(Context context, Looper looper, tl4 tl4Var, Object obj, yb5 yb5Var, zb5 zb5Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = tl4Var.f;
                Integer num = (Integer) tl4Var.h;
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
                return new l3b(context, looper, tl4Var, bundle, yb5Var, zb5Var);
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
                        tl4Var.getClass();
                        ((vp) obj).getClass();
                        return new ey5(e38.W5, tl4Var, yb5Var, zb5Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        tl4Var.getClass();
                        ((vp) obj).getClass();
                        return new kcf(429, tl4Var, yb5Var, zb5Var, context, looper);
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
                        return new pff(e38.e5, tl4Var, yb5Var, zb5Var, context, looper);
                    case 5:
                        return new odf(449, tl4Var, yb5Var, zb5Var, context, looper);
                    case 6:
                        return new kff(context, looper, tl4Var, (wnd) obj, yb5Var, zb5Var);
                    case 8:
                        return new vff(tl4Var, yb5Var, zb5Var, context, looper);
                    case 11:
                        return new tsh(e38.J1, tl4Var, yb5Var, zb5Var, context, looper);
                    case 14:
                        return new ozf(tl4Var, yb5Var, zb5Var, context, looper);
                    case 15:
                        return new kif(19, tl4Var, yb5Var, zb5Var, context, looper);
                    case 17:
                        return new yyf(457, tl4Var, yb5Var, zb5Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        tl4Var.getClass();
                        ((vp) obj).getClass();
                        return new sbh(380, tl4Var, yb5Var, zb5Var, context, looper);
                }
            case 7:
                return new cgf(context, looper, tl4Var, (bgf) obj, yb5Var, zb5Var);
            case 9:
                return new dgf(context, looper, tl4Var, (GoogleSignInOptions) obj, yb5Var, zb5Var);
            case 10:
                return new tyg(40, tl4Var, yb5Var, zb5Var, context, looper);
            case 12:
                lve lveVar = (lve) obj;
                if (lveVar == null) {
                    lveVar = new lve(new o20());
                }
                return new zhf(lveVar.a, tl4Var, yb5Var, zb5Var, context, looper);
            case 13:
                fg1 fg1Var = (fg1) obj;
                g4h.i(fg1Var, "Setting the API options is required.");
                return new eth(context, looper, tl4Var, fg1Var.a, fg1Var.c, fg1Var.d, yb5Var, zb5Var);
            case 16:
                fg1 fg1Var2 = (fg1) obj;
                g4h.i(fg1Var2, "Setting the API options is required.");
                return new rsh(context, looper, tl4Var, fg1Var2.a, fg1Var2.b, fg1Var2.c, yb5Var, zb5Var);
            case 18:
                return new dwg(tl4Var, yb5Var, zb5Var, context, looper);
            case 20:
                return new ygh(e38.q2, tl4Var, yb5Var, zb5Var, context, looper);
            case 21:
                return new pif(tl4Var, yb5Var, zb5Var, context, looper);
            case 22:
                return new ijh(e38.d2, tl4Var, yb5Var, zb5Var, context, looper);
        }
    }
}
