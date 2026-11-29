// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mt5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ mt5(byte b) {
        this.a = b;
    }

    public final w15 a(Context context, Looper looper, q0c q0cVar, Object obj, c25 c25Var, d25 d25Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = q0cVar.f;
                Integer num = (Integer) q0cVar.h;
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
                return new sna(context, looper, q0cVar, bundle, c25Var, d25Var);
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
                        q0cVar.getClass();
                        ((wo) obj).getClass();
                        return new wn5(op7.W5, c25Var, d25Var, q0cVar, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        q0cVar.getClass();
                        ((wo) obj).getClass();
                        return new k8d(429, c25Var, d25Var, q0cVar, context, looper);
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
                        return new nbd(op7.e5, c25Var, d25Var, q0cVar, context, looper);
                    case 5:
                        return new o9d(449, c25Var, d25Var, q0cVar, context, looper);
                    case 6:
                        return new ibd(context, looper, q0cVar, (knb) obj, c25Var, d25Var);
                    case 8:
                        return new sbd(c25Var, d25Var, q0cVar, context, looper);
                    case 11:
                        return new zof(op7.J1, c25Var, d25Var, q0cVar, context, looper);
                    case 14:
                        return new rvd(c25Var, d25Var, q0cVar, context, looper);
                    case 15:
                        return new ked(19, c25Var, d25Var, q0cVar, context, looper);
                    case 17:
                        return new avd(457, c25Var, d25Var, q0cVar, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        q0cVar.getClass();
                        ((wo) obj).getClass();
                        return new z7f(380, c25Var, d25Var, q0cVar, context, looper);
                }
            case 7:
                return new zbd(context, looper, q0cVar, (ybd) obj, c25Var, d25Var);
            case 9:
                return new acd(context, looper, q0cVar, (GoogleSignInOptions) obj, c25Var, d25Var);
            case 10:
                return new zue(40, c25Var, d25Var, q0cVar, context, looper);
            case 12:
                vrc vrcVar = (vrc) obj;
                if (vrcVar == null) {
                    vrcVar = new vrc(new d10());
                }
                return new wdd(vrcVar.a, c25Var, d25Var, q0cVar, context, looper);
            case 13:
                he1 he1Var = (he1) obj;
                hze.i(he1Var, "Setting the API options is required.");
                return new kpf(context, looper, q0cVar, he1Var.a, he1Var.c, he1Var.d, c25Var, d25Var);
            case 16:
                he1 he1Var2 = (he1) obj;
                hze.i(he1Var2, "Setting the API options is required.");
                return new xof(context, looper, q0cVar, he1Var2.a, he1Var2.b, he1Var2.c, c25Var, d25Var);
            case 18:
                return new jse(c25Var, d25Var, q0cVar, context, looper);
            case 20:
                return new edf(op7.q2, c25Var, d25Var, q0cVar, context, looper);
            case 21:
                return new ped(c25Var, d25Var, q0cVar, context, looper);
            case 22:
                return new pff(op7.d2, c25Var, d25Var, q0cVar, context, looper);
        }
    }
}
