// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nv5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ nv5(byte b) {
        this.a = b;
    }

    public final o35 a(Context context, Looper looper, ag4 ag4Var, Object obj, v35 v35Var, w35 w35Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = ag4Var.f;
                Integer num = (Integer) ag4Var.h;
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
                return new oqa(context, looper, ag4Var, bundle, v35Var, w35Var);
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
                        ag4Var.getClass();
                        ((jo) obj).getClass();
                        return new xp5(es7.W5, ag4Var, v35Var, w35Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        ag4Var.getClass();
                        ((jo) obj).getClass();
                        return new sbd(429, ag4Var, v35Var, w35Var, context, looper);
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
                        return new ved(es7.e5, ag4Var, v35Var, w35Var, context, looper);
                    case 5:
                        return new wcd(449, ag4Var, v35Var, w35Var, context, looper);
                    case 6:
                        return new qed(context, looper, ag4Var, (hqb) obj, v35Var, w35Var);
                    case 8:
                        return new afd(ag4Var, v35Var, w35Var, context, looper);
                    case 11:
                        return new hsf(es7.J1, ag4Var, v35Var, w35Var, context, looper);
                    case 14:
                        return new azd(ag4Var, v35Var, w35Var, context, looper);
                    case 15:
                        return new shd(19, ag4Var, v35Var, w35Var, context, looper);
                    case 17:
                        return new jyd(457, ag4Var, v35Var, w35Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        ag4Var.getClass();
                        ((jo) obj).getClass();
                        return new hbf(380, ag4Var, v35Var, w35Var, context, looper);
                }
            case 7:
                return new hfd(context, looper, ag4Var, (gfd) obj, v35Var, w35Var);
            case 9:
                return new ifd(context, looper, ag4Var, (GoogleSignInOptions) obj, v35Var, w35Var);
            case 10:
                return new gye(40, ag4Var, v35Var, w35Var, context, looper);
            case 12:
                vuc vucVar = (vuc) obj;
                if (vucVar == null) {
                    vucVar = new vuc(new c10());
                }
                return new ehd(vucVar.a, ag4Var, v35Var, w35Var, context, looper);
            case 13:
                he1 he1Var = (he1) obj;
                u2f.i(he1Var, "Setting the API options is required.");
                return new ssf(context, looper, ag4Var, he1Var.a, he1Var.c, he1Var.d, v35Var, w35Var);
            case 16:
                he1 he1Var2 = (he1) obj;
                u2f.i(he1Var2, "Setting the API options is required.");
                return new fsf(context, looper, ag4Var, he1Var2.a, he1Var2.b, he1Var2.c, v35Var, w35Var);
            case 18:
                return new qve(ag4Var, v35Var, w35Var, context, looper);
            case 20:
                return new mgf(es7.q2, ag4Var, v35Var, w35Var, context, looper);
            case 21:
                return new xhd(ag4Var, v35Var, w35Var, context, looper);
            case 22:
                return new xif(es7.d2, ag4Var, v35Var, w35Var, context, looper);
        }
    }
}
