// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ex5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ex5(byte b) {
        this.a = b;
    }

    public final h55 a(Context context, Looper looper, rg4 rg4Var, Object obj, n55 n55Var, o55 o55Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = rg4Var.f;
                Integer num = (Integer) rg4Var.h;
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
                return new dta(context, looper, rg4Var, bundle, n55Var, o55Var);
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
                        rg4Var.getClass();
                        ((vo) obj).getClass();
                        return new pr5(dv7.W5, rg4Var, n55Var, o55Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        rg4Var.getClass();
                        ((vo) obj).getClass();
                        return new ged(429, rg4Var, n55Var, o55Var, context, looper);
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
                        return new khd(dv7.e5, rg4Var, n55Var, o55Var, context, looper);
                    case 5:
                        return new kfd(449, rg4Var, n55Var, o55Var, context, looper);
                    case 6:
                        return new fhd(context, looper, rg4Var, (xsb) obj, n55Var, o55Var);
                    case 8:
                        return new ohd(rg4Var, n55Var, o55Var, context, looper);
                    case 11:
                        return new vuf(dv7.J1, rg4Var, n55Var, o55Var, context, looper);
                    case 14:
                        return new n1e(rg4Var, n55Var, o55Var, context, looper);
                    case 15:
                        return new gkd(19, rg4Var, n55Var, o55Var, context, looper);
                    case 17:
                        return new w0e(457, rg4Var, n55Var, o55Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        rg4Var.getClass();
                        ((vo) obj).getClass();
                        return new vdf(380, rg4Var, n55Var, o55Var, context, looper);
                }
            case 7:
                return new vhd(context, looper, rg4Var, (uhd) obj, n55Var, o55Var);
            case 9:
                return new whd(context, looper, rg4Var, (GoogleSignInOptions) obj, n55Var, o55Var);
            case 10:
                return new v0f(40, rg4Var, n55Var, o55Var, context, looper);
            case 12:
                lxc lxcVar = (lxc) obj;
                if (lxcVar == null) {
                    lxcVar = new lxc(new m10());
                }
                return new sjd(lxcVar.a, rg4Var, n55Var, o55Var, context, looper);
            case 13:
                re1 re1Var = (re1) obj;
                o5f.i(re1Var, "Setting the API options is required.");
                return new hvf(context, looper, rg4Var, re1Var.a, re1Var.c, re1Var.d, n55Var, o55Var);
            case 16:
                re1 re1Var2 = (re1) obj;
                o5f.i(re1Var2, "Setting the API options is required.");
                return new tuf(context, looper, rg4Var, re1Var2.a, re1Var2.b, re1Var2.c, n55Var, o55Var);
            case 18:
                return new fye(rg4Var, n55Var, o55Var, context, looper);
            case 20:
                return new ajf(dv7.q2, rg4Var, n55Var, o55Var, context, looper);
            case 21:
                return new lkd(rg4Var, n55Var, o55Var, context, looper);
            case 22:
                return new llf(dv7.d2, rg4Var, n55Var, o55Var, context, looper);
        }
    }
}
