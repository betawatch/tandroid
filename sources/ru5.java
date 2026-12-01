// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ru5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ru5(byte b) {
        this.a = b;
    }

    public final s25 a(Context context, Looper looper, df4 df4Var, Object obj, z25 z25Var, a35 a35Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = df4Var.f;
                Integer num = (Integer) df4Var.h;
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
                return new ypa(context, looper, df4Var, bundle, z25Var, a35Var);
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
                        df4Var.getClass();
                        ((un) obj).getClass();
                        return new bp5(or7.W5, df4Var, z25Var, a35Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        df4Var.getClass();
                        ((un) obj).getClass();
                        return new uad(429, df4Var, z25Var, a35Var, context, looper);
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
                        return new xdd(or7.e5, df4Var, z25Var, a35Var, context, looper);
                    case 5:
                        return new ybd(449, df4Var, z25Var, a35Var, context, looper);
                    case 6:
                        return new sdd(context, looper, df4Var, (opb) obj, z25Var, a35Var);
                    case 8:
                        return new bed(df4Var, z25Var, a35Var, context, looper);
                    case 11:
                        return new irf(or7.J1, df4Var, z25Var, a35Var, context, looper);
                    case 14:
                        return new byd(df4Var, z25Var, a35Var, context, looper);
                    case 15:
                        return new ugd(19, df4Var, z25Var, a35Var, context, looper);
                    case 17:
                        return new kxd(457, df4Var, z25Var, a35Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        df4Var.getClass();
                        ((un) obj).getClass();
                        return new iaf(380, df4Var, z25Var, a35Var, context, looper);
                }
            case 7:
                return new ied(context, looper, df4Var, (hed) obj, z25Var, a35Var);
            case 9:
                return new jed(context, looper, df4Var, (GoogleSignInOptions) obj, z25Var, a35Var);
            case 10:
                return new jxe(40, df4Var, z25Var, a35Var, context, looper);
            case 12:
                auc aucVar = (auc) obj;
                if (aucVar == null) {
                    aucVar = new auc(new o00());
                }
                return new ggd(aucVar.a, df4Var, z25Var, a35Var, context, looper);
            case 13:
                ud1 ud1Var = (ud1) obj;
                x1f.i(ud1Var, "Setting the API options is required.");
                return new trf(context, looper, df4Var, ud1Var.a, ud1Var.c, ud1Var.d, z25Var, a35Var);
            case 16:
                ud1 ud1Var2 = (ud1) obj;
                x1f.i(ud1Var2, "Setting the API options is required.");
                return new grf(context, looper, df4Var, ud1Var2.a, ud1Var2.b, ud1Var2.c, z25Var, a35Var);
            case 18:
                return new tue(df4Var, z25Var, a35Var, context, looper);
            case 20:
                return new nff(or7.q2, df4Var, z25Var, a35Var, context, looper);
            case 21:
                return new zgd(df4Var, z25Var, a35Var, context, looper);
            case 22:
                return new yhf(or7.d2, df4Var, z25Var, a35Var, context, looper);
        }
    }
}
