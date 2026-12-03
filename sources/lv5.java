// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lv5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ lv5(byte b) {
        this.a = b;
    }

    public final m35 a(Context context, Looper looper, yf4 yf4Var, Object obj, t35 t35Var, u35 u35Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = yf4Var.f;
                Integer num = (Integer) yf4Var.h;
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
                return new nqa(context, looper, yf4Var, bundle, t35Var, u35Var);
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
                        yf4Var.getClass();
                        ((io) obj).getClass();
                        return new vp5(ds7.W5, yf4Var, t35Var, u35Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        yf4Var.getClass();
                        ((io) obj).getClass();
                        return new sbd(429, yf4Var, t35Var, u35Var, context, looper);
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
                        return new ved(ds7.e5, yf4Var, t35Var, u35Var, context, looper);
                    case 5:
                        return new wcd(449, yf4Var, t35Var, u35Var, context, looper);
                    case 6:
                        return new qed(context, looper, yf4Var, (gqb) obj, t35Var, u35Var);
                    case 8:
                        return new afd(yf4Var, t35Var, u35Var, context, looper);
                    case 11:
                        return new hsf(ds7.J1, yf4Var, t35Var, u35Var, context, looper);
                    case 14:
                        return new azd(yf4Var, t35Var, u35Var, context, looper);
                    case 15:
                        return new shd(19, yf4Var, t35Var, u35Var, context, looper);
                    case 17:
                        return new jyd(457, yf4Var, t35Var, u35Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        yf4Var.getClass();
                        ((io) obj).getClass();
                        return new hbf(380, yf4Var, t35Var, u35Var, context, looper);
                }
            case 7:
                return new hfd(context, looper, yf4Var, (gfd) obj, t35Var, u35Var);
            case 9:
                return new ifd(context, looper, yf4Var, (GoogleSignInOptions) obj, t35Var, u35Var);
            case 10:
                return new gye(40, yf4Var, t35Var, u35Var, context, looper);
            case 12:
                uuc uucVar = (uuc) obj;
                if (uucVar == null) {
                    uucVar = new uuc(new b10());
                }
                return new ehd(uucVar.a, yf4Var, t35Var, u35Var, context, looper);
            case 13:
                ge1 ge1Var = (ge1) obj;
                u2f.i(ge1Var, "Setting the API options is required.");
                return new ssf(context, looper, yf4Var, ge1Var.a, ge1Var.c, ge1Var.d, t35Var, u35Var);
            case 16:
                ge1 ge1Var2 = (ge1) obj;
                u2f.i(ge1Var2, "Setting the API options is required.");
                return new fsf(context, looper, yf4Var, ge1Var2.a, ge1Var2.b, ge1Var2.c, t35Var, u35Var);
            case 18:
                return new qve(yf4Var, t35Var, u35Var, context, looper);
            case 20:
                return new mgf(ds7.q2, yf4Var, t35Var, u35Var, context, looper);
            case 21:
                return new xhd(yf4Var, t35Var, u35Var, context, looper);
            case 22:
                return new xif(ds7.d2, yf4Var, t35Var, u35Var, context, looper);
        }
    }
}
