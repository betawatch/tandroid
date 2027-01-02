// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jt5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ jt5(byte b) {
        this.a = b;
    }

    public final a35 a(Context context, Looper looper, ee4 ee4Var, Object obj, g35 g35Var, h35 h35Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = ee4Var.f;
                Integer num = (Integer) ee4Var.h;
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
                return new sia(context, looper, ee4Var, bundle, g35Var, h35Var);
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
                        ee4Var.getClass();
                        ((kp) obj).getClass();
                        return new mn5(jq7.W5, ee4Var, g35Var, h35Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        ee4Var.getClass();
                        ((kp) obj).getClass();
                        return new aeg(429, ee4Var, g35Var, h35Var, context, looper);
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
                        return new dhg(jq7.e5, ee4Var, g35Var, h35Var, context, looper);
                    case 5:
                        return new efg(449, ee4Var, g35Var, h35Var, context, looper);
                    case 6:
                        return new ygg(context, looper, ee4Var, (lre) obj, g35Var, h35Var);
                    case 8:
                        return new hhg(ee4Var, g35Var, h35Var, context, looper);
                    case 11:
                        return new yti(jq7.J1, ee4Var, g35Var, h35Var, context, looper);
                    case 14:
                        return new x0h(ee4Var, g35Var, h35Var, context, looper);
                    case 15:
                        return new ujg(19, ee4Var, g35Var, h35Var, context, looper);
                    case 17:
                        return new g0h(457, ee4Var, g35Var, h35Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        ee4Var.getClass();
                        ((kp) obj).getClass();
                        return new bdi(380, ee4Var, g35Var, h35Var, context, looper);
                }
            case 7:
                return new ohg(context, looper, ee4Var, (nhg) obj, g35Var, h35Var);
            case 9:
                return new phg(context, looper, ee4Var, (GoogleSignInOptions) obj, g35Var, h35Var);
            case 10:
                return new b0i(40, ee4Var, g35Var, h35Var, context, looper);
            case 12:
                txf txfVar = (txf) obj;
                if (txfVar == null) {
                    txfVar = new txf(new t10());
                }
                return new jjg(txfVar.a, ee4Var, g35Var, h35Var, context, looper);
            case 13:
                ce1 ce1Var = (ce1) obj;
                c7i.i(ce1Var, "Setting the API options is required.");
                return new jui(context, looper, ee4Var, ce1Var.a, ce1Var.c, ce1Var.d, g35Var, h35Var);
            case 16:
                ce1 ce1Var2 = (ce1) obj;
                c7i.i(ce1Var2, "Setting the API options is required.");
                return new wti(context, looper, ee4Var, ce1Var2.a, ce1Var2.b, ce1Var2.c, g35Var, h35Var);
            case 18:
                return new lxh(ee4Var, g35Var, h35Var, context, looper);
            case 20:
                return new gii(jq7.q2, ee4Var, g35Var, h35Var, context, looper);
            case 21:
                return new zjg(ee4Var, g35Var, h35Var, context, looper);
            case 22:
                return new qki(jq7.d2, ee4Var, g35Var, h35Var, context, looper);
        }
    }
}
