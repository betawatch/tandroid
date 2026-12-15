// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ay5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ay5(byte b) {
        this.a = b;
    }

    public final y55 a(Context context, Looper looper, gh4 gh4Var, Object obj, f65 f65Var, g65 g65Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = gh4Var.f;
                Integer num = (Integer) gh4Var.h;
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
                return new iua(context, looper, gh4Var, bundle, f65Var, g65Var);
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
                        gh4Var.getClass();
                        ((wo) obj).getClass();
                        return new ls5(rv7.W5, gh4Var, f65Var, g65Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        gh4Var.getClass();
                        ((wo) obj).getClass();
                        return new agd(429, gh4Var, f65Var, g65Var, context, looper);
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
                        return new fjd(rv7.e5, gh4Var, f65Var, g65Var, context, looper);
                    case 5:
                        return new ehd(449, gh4Var, f65Var, g65Var, context, looper);
                    case 6:
                        return new zid(context, looper, gh4Var, (nub) obj, f65Var, g65Var);
                    case 8:
                        return new jjd(gh4Var, f65Var, g65Var, context, looper);
                    case 11:
                        return new qwf(rv7.J1, gh4Var, f65Var, g65Var, context, looper);
                    case 14:
                        return new i3e(gh4Var, f65Var, g65Var, context, looper);
                    case 15:
                        return new bmd(19, gh4Var, f65Var, g65Var, context, looper);
                    case 17:
                        return new s2e(457, gh4Var, f65Var, g65Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        gh4Var.getClass();
                        ((wo) obj).getClass();
                        return new pff(380, gh4Var, f65Var, g65Var, context, looper);
                }
            case 7:
                return new qjd(context, looper, gh4Var, (pjd) obj, f65Var, g65Var);
            case 9:
                return new rjd(context, looper, gh4Var, (GoogleSignInOptions) obj, f65Var, g65Var);
            case 10:
                return new p2f(40, gh4Var, f65Var, g65Var, context, looper);
            case 12:
                ezc ezcVar = (ezc) obj;
                if (ezcVar == null) {
                    ezcVar = new ezc(new l10());
                }
                return new nld(ezcVar.a, gh4Var, f65Var, g65Var, context, looper);
            case 13:
                ue1 ue1Var = (ue1) obj;
                j7f.i(ue1Var, "Setting the API options is required.");
                return new bxf(context, looper, gh4Var, ue1Var.a, ue1Var.c, ue1Var.d, f65Var, g65Var);
            case 16:
                ue1 ue1Var2 = (ue1) obj;
                j7f.i(ue1Var2, "Setting the API options is required.");
                return new owf(context, looper, gh4Var, ue1Var2.a, ue1Var2.b, ue1Var2.c, f65Var, g65Var);
            case 18:
                return new zze(gh4Var, f65Var, g65Var, context, looper);
            case 20:
                return new ukf(rv7.q2, gh4Var, f65Var, g65Var, context, looper);
            case 21:
                return new gmd(gh4Var, f65Var, g65Var, context, looper);
            case 22:
                return new fnf(rv7.d2, gh4Var, f65Var, g65Var, context, looper);
        }
    }
}
