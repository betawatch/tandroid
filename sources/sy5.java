// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sy5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ sy5(byte b) {
        this.a = b;
    }

    public final q75 a(Context context, Looper looper, bi4 bi4Var, Object obj, x75 x75Var, y75 y75Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = bi4Var.f;
                Integer num = (Integer) bi4Var.h;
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
                return new gua(context, looper, bi4Var, bundle, x75Var, y75Var);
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
                        bi4Var.getClass();
                        ((ip) obj).getClass();
                        return new rs5(ex7.W5, bi4Var, x75Var, y75Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        bi4Var.getClass();
                        ((ip) obj).getClass();
                        return new o6g(429, bi4Var, x75Var, y75Var, context, looper);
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
                        return new t9g(ex7.e5, bi4Var, x75Var, y75Var, context, looper);
                    case 5:
                        return new s7g(449, bi4Var, x75Var, y75Var, context, looper);
                    case 6:
                        return new n9g(context, looper, bi4Var, (eie) obj, x75Var, y75Var);
                    case 8:
                        return new x9g(bi4Var, x75Var, y75Var, context, looper);
                    case 11:
                        return new umi(ex7.J1, bi4Var, x75Var, y75Var, context, looper);
                    case 14:
                        return new qtg(bi4Var, x75Var, y75Var, context, looper);
                    case 15:
                        return new lcg(19, bi4Var, x75Var, y75Var, context, looper);
                    case 17:
                        return new zsg(457, bi4Var, x75Var, y75Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        bi4Var.getClass();
                        ((ip) obj).getClass();
                        return new t5i(380, bi4Var, x75Var, y75Var, context, looper);
                }
            case 7:
                return new eag(context, looper, bi4Var, (dag) obj, x75Var, y75Var);
            case 9:
                return new fag(context, looper, bi4Var, (GoogleSignInOptions) obj, x75Var, y75Var);
            case 10:
                return new ush(40, bi4Var, x75Var, y75Var, context, looper);
            case 12:
                spf spfVar = (spf) obj;
                if (spfVar == null) {
                    spfVar = new spf(new z10());
                }
                return new acg(spfVar.a, bi4Var, x75Var, y75Var, context, looper);
            case 13:
                xe1 xe1Var = (xe1) obj;
                ryh.i(xe1Var, "Setting the API options is required.");
                return new fni(context, looper, bi4Var, xe1Var.a, xe1Var.c, xe1Var.d, x75Var, y75Var);
            case 16:
                xe1 xe1Var2 = (xe1) obj;
                ryh.i(xe1Var2, "Setting the API options is required.");
                return new smi(context, looper, bi4Var, xe1Var2.a, xe1Var2.b, xe1Var2.c, x75Var, y75Var);
            case 18:
                return new eqh(bi4Var, x75Var, y75Var, context, looper);
            case 20:
                return new zai(ex7.q2, bi4Var, x75Var, y75Var, context, looper);
            case 21:
                return new qcg(bi4Var, x75Var, y75Var, context, looper);
            case 22:
                return new jdi(ex7.d2, bi4Var, x75Var, y75Var, context, looper);
        }
    }
}
