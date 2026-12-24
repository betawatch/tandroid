// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class oy5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ oy5(byte b) {
        this.a = b;
    }

    public final k65 a(Context context, Looper looper, eh4 eh4Var, Object obj, q65 q65Var, r65 r65Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = eh4Var.f;
                Integer num = (Integer) eh4Var.h;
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
                return new cwa(context, looper, eh4Var, bundle, q65Var, r65Var);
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
                        eh4Var.getClass();
                        ((wo) obj).getClass();
                        return new zs5(xw7.W5, eh4Var, q65Var, r65Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        eh4Var.getClass();
                        ((wo) obj).getClass();
                        return new ojd(429, eh4Var, q65Var, r65Var, context, looper);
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
                        return new rmd(xw7.e5, eh4Var, q65Var, r65Var, context, looper);
                    case 5:
                        return new skd(449, eh4Var, q65Var, r65Var, context, looper);
                    case 6:
                        return new mmd(context, looper, eh4Var, (xwb) obj, q65Var, r65Var);
                    case 8:
                        return new vmd(eh4Var, q65Var, r65Var, context, looper);
                    case 11:
                        return new c0g(xw7.J1, eh4Var, q65Var, r65Var, context, looper);
                    case 14:
                        return new v6e(eh4Var, q65Var, r65Var, context, looper);
                    case 15:
                        return new npd(19, eh4Var, q65Var, r65Var, context, looper);
                    case 17:
                        return new f6e(457, eh4Var, q65Var, r65Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        eh4Var.getClass();
                        ((wo) obj).getClass();
                        return new cjf(380, eh4Var, q65Var, r65Var, context, looper);
                }
            case 7:
                return new cnd(context, looper, eh4Var, (bnd) obj, q65Var, r65Var);
            case 9:
                return new dnd(context, looper, eh4Var, (GoogleSignInOptions) obj, q65Var, r65Var);
            case 10:
                return new c6f(40, eh4Var, q65Var, r65Var, context, looper);
            case 12:
                p2d p2dVar = (p2d) obj;
                if (p2dVar == null) {
                    p2dVar = new p2d(new l10());
                }
                return new zod(p2dVar.a, eh4Var, q65Var, r65Var, context, looper);
            case 13:
                qe1 qe1Var = (qe1) obj;
                saf.i(qe1Var, "Setting the API options is required.");
                return new n0g(context, looper, eh4Var, qe1Var.a, qe1Var.c, qe1Var.d, q65Var, r65Var);
            case 16:
                qe1 qe1Var2 = (qe1) obj;
                saf.i(qe1Var2, "Setting the API options is required.");
                return new a0g(context, looper, eh4Var, qe1Var2.a, qe1Var2.b, qe1Var2.c, q65Var, r65Var);
            case 18:
                return new l3f(eh4Var, q65Var, r65Var, context, looper);
            case 20:
                return new hof(xw7.q2, eh4Var, q65Var, r65Var, context, looper);
            case 21:
                return new spd(eh4Var, q65Var, r65Var, context, looper);
            case 22:
                return new sqf(xw7.d2, eh4Var, q65Var, r65Var, context, looper);
        }
    }
}
