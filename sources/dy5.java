// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dy5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ dy5(byte b) {
        this.a = b;
    }

    public final b65 a(Context context, Looper looper, hh4 hh4Var, Object obj, i65 i65Var, j65 j65Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = hh4Var.f;
                Integer num = (Integer) hh4Var.h;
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
                return new lua(context, looper, hh4Var, bundle, i65Var, j65Var);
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
                        hh4Var.getClass();
                        ((wo) obj).getClass();
                        return new os5(uv7.W5, hh4Var, i65Var, j65Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        hh4Var.getClass();
                        ((wo) obj).getClass();
                        return new egd(429, hh4Var, i65Var, j65Var, context, looper);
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
                        return new jjd(uv7.e5, hh4Var, i65Var, j65Var, context, looper);
                    case 5:
                        return new ihd(449, hh4Var, i65Var, j65Var, context, looper);
                    case 6:
                        return new djd(context, looper, hh4Var, (rub) obj, i65Var, j65Var);
                    case 8:
                        return new njd(hh4Var, i65Var, j65Var, context, looper);
                    case 11:
                        return new uwf(uv7.J1, hh4Var, i65Var, j65Var, context, looper);
                    case 14:
                        return new m3e(hh4Var, i65Var, j65Var, context, looper);
                    case 15:
                        return new fmd(19, hh4Var, i65Var, j65Var, context, looper);
                    case 17:
                        return new w2e(457, hh4Var, i65Var, j65Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        hh4Var.getClass();
                        ((wo) obj).getClass();
                        return new tff(380, hh4Var, i65Var, j65Var, context, looper);
                }
            case 7:
                return new ujd(context, looper, hh4Var, (tjd) obj, i65Var, j65Var);
            case 9:
                return new vjd(context, looper, hh4Var, (GoogleSignInOptions) obj, i65Var, j65Var);
            case 10:
                return new t2f(40, hh4Var, i65Var, j65Var, context, looper);
            case 12:
                izc izcVar = (izc) obj;
                if (izcVar == null) {
                    izcVar = new izc(new l10());
                }
                return new rld(izcVar.a, hh4Var, i65Var, j65Var, context, looper);
            case 13:
                ue1 ue1Var = (ue1) obj;
                n7f.i(ue1Var, "Setting the API options is required.");
                return new fxf(context, looper, hh4Var, ue1Var.a, ue1Var.c, ue1Var.d, i65Var, j65Var);
            case 16:
                ue1 ue1Var2 = (ue1) obj;
                n7f.i(ue1Var2, "Setting the API options is required.");
                return new swf(context, looper, hh4Var, ue1Var2.a, ue1Var2.b, ue1Var2.c, i65Var, j65Var);
            case 18:
                return new d0f(hh4Var, i65Var, j65Var, context, looper);
            case 20:
                return new ykf(uv7.q2, hh4Var, i65Var, j65Var, context, looper);
            case 21:
                return new kmd(hh4Var, i65Var, j65Var, context, looper);
            case 22:
                return new jnf(uv7.d2, hh4Var, i65Var, j65Var, context, looper);
        }
    }
}
