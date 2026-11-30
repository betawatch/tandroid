// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rs5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rs5(byte b) {
        this.a = b;
    }

    public final a15 a(Context context, Looper looper, f0c f0cVar, Object obj, h15 h15Var, i15 i15Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = f0cVar.f;
                Integer num = (Integer) f0cVar.h;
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
                return new jna(context, looper, f0cVar, bundle, h15Var, i15Var);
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
                        f0cVar.getClass();
                        ((un) obj).getClass();
                        return new bn5(ep7.W5, h15Var, i15Var, f0cVar, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        f0cVar.getClass();
                        ((un) obj).getClass();
                        return new y7d(429, h15Var, i15Var, f0cVar, context, looper);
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
                        return new bbd(ep7.e5, h15Var, i15Var, f0cVar, context, looper);
                    case 5:
                        return new c9d(449, h15Var, i15Var, f0cVar, context, looper);
                    case 6:
                        return new wad(context, looper, f0cVar, (ymb) obj, h15Var, i15Var);
                    case 8:
                        return new fbd(h15Var, i15Var, f0cVar, context, looper);
                    case 11:
                        return new nof(ep7.J1, h15Var, i15Var, f0cVar, context, looper);
                    case 14:
                        return new evd(h15Var, i15Var, f0cVar, context, looper);
                    case 15:
                        return new ydd(19, h15Var, i15Var, f0cVar, context, looper);
                    case 17:
                        return new oud(457, h15Var, i15Var, f0cVar, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        f0cVar.getClass();
                        ((un) obj).getClass();
                        return new n7f(380, h15Var, i15Var, f0cVar, context, looper);
                }
            case 7:
                return new mbd(context, looper, f0cVar, (lbd) obj, h15Var, i15Var);
            case 9:
                return new nbd(context, looper, f0cVar, (GoogleSignInOptions) obj, h15Var, i15Var);
            case 10:
                return new nue(40, h15Var, i15Var, f0cVar, context, looper);
            case 12:
                lrc lrcVar = (lrc) obj;
                if (lrcVar == null) {
                    lrcVar = new lrc(new d00());
                }
                return new kdd(lrcVar.a, h15Var, i15Var, f0cVar, context, looper);
            case 13:
                id1 id1Var = (id1) obj;
                vye.i(id1Var, "Setting the API options is required.");
                return new yof(context, looper, f0cVar, id1Var.a, id1Var.c, id1Var.d, h15Var, i15Var);
            case 16:
                id1 id1Var2 = (id1) obj;
                vye.i(id1Var2, "Setting the API options is required.");
                return new lof(context, looper, f0cVar, id1Var2.a, id1Var2.b, id1Var2.c, h15Var, i15Var);
            case 18:
                return new xre(h15Var, i15Var, f0cVar, context, looper);
            case 20:
                return new scf(ep7.q2, h15Var, i15Var, f0cVar, context, looper);
            case 21:
                return new ded(h15Var, i15Var, f0cVar, context, looper);
            case 22:
                return new dff(ep7.d2, h15Var, i15Var, f0cVar, context, looper);
        }
    }
}
