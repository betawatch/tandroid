// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ut5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ut5(byte b) {
        this.a = b;
    }

    public final v15 a(Context context, Looper looper, ie4 ie4Var, Object obj, b25 b25Var, c25 c25Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = ie4Var.f;
                Integer num = (Integer) ie4Var.h;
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
                return new qoa(context, looper, ie4Var, bundle, b25Var, c25Var);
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
                        ie4Var.getClass();
                        ((vn) obj).getClass();
                        return new fo5(lq7.W5, ie4Var, b25Var, c25Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        ie4Var.getClass();
                        ((vn) obj).getClass();
                        return new q9d(429, ie4Var, b25Var, c25Var, context, looper);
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
                        return new tcd(lq7.e5, ie4Var, b25Var, c25Var, context, looper);
                    case 5:
                        return new uad(449, ie4Var, b25Var, c25Var, context, looper);
                    case 6:
                        return new ocd(context, looper, ie4Var, (gob) obj, b25Var, c25Var);
                    case 8:
                        return new ycd(ie4Var, b25Var, c25Var, context, looper);
                    case 11:
                        return new fqf(lq7.J1, ie4Var, b25Var, c25Var, context, looper);
                    case 14:
                        return new xwd(ie4Var, b25Var, c25Var, context, looper);
                    case 15:
                        return new qfd(19, ie4Var, b25Var, c25Var, context, looper);
                    case 17:
                        return new gwd(457, ie4Var, b25Var, c25Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        ie4Var.getClass();
                        ((vn) obj).getClass();
                        return new f9f(380, ie4Var, b25Var, c25Var, context, looper);
                }
            case 7:
                return new fdd(context, looper, ie4Var, (edd) obj, b25Var, c25Var);
            case 9:
                return new gdd(context, looper, ie4Var, (GoogleSignInOptions) obj, b25Var, c25Var);
            case 10:
                return new gwe(40, ie4Var, b25Var, c25Var, context, looper);
            case 12:
                vsc vscVar = (vsc) obj;
                if (vscVar == null) {
                    vscVar = new vsc(new d00());
                }
                return new cfd(vscVar.a, ie4Var, b25Var, c25Var, context, looper);
            case 13:
                id1 id1Var = (id1) obj;
                r0f.i(id1Var, "Setting the API options is required.");
                return new qqf(context, looper, ie4Var, id1Var.a, id1Var.c, id1Var.d, b25Var, c25Var);
            case 16:
                id1 id1Var2 = (id1) obj;
                r0f.i(id1Var2, "Setting the API options is required.");
                return new dqf(context, looper, ie4Var, id1Var2.a, id1Var2.b, id1Var2.c, b25Var, c25Var);
            case 18:
                return new qte(ie4Var, b25Var, c25Var, context, looper);
            case 20:
                return new kef(lq7.q2, ie4Var, b25Var, c25Var, context, looper);
            case 21:
                return new vfd(ie4Var, b25Var, c25Var, context, looper);
            case 22:
                return new vgf(lq7.d2, ie4Var, b25Var, c25Var, context, looper);
        }
    }
}
