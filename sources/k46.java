// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k46 {
    public final /* synthetic */ byte a;

    public /* synthetic */ k46(byte b) {
        this.a = b;
    }

    public final vb5 a(Context context, Looper looper, yl4 yl4Var, Object obj, bc5 bc5Var, cc5 cc5Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = yl4Var.f;
                Integer num = (Integer) yl4Var.h;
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
                return new t2b(context, looper, yl4Var, bundle, bc5Var, cc5Var);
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
                        yl4Var.getClass();
                        ((xp) obj).getClass();
                        return new jy5(v28.W5, yl4Var, bc5Var, cc5Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        yl4Var.getClass();
                        ((xp) obj).getClass();
                        return new vrd(429, yl4Var, bc5Var, cc5Var, context, looper);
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
                        return new avd(v28.e5, yl4Var, bc5Var, cc5Var, context, looper);
                    case 5:
                        return new zsd(449, yl4Var, bc5Var, cc5Var, context, looper);
                    case 6:
                        return new vud(context, looper, yl4Var, (l3c) obj, bc5Var, cc5Var);
                    case 8:
                        return new fvd(yl4Var, bc5Var, cc5Var, context, looper);
                    case 11:
                        return new d8g(v28.J1, yl4Var, bc5Var, cc5Var, context, looper);
                    case 14:
                        return new zee(yl4Var, bc5Var, cc5Var, context, looper);
                    case 15:
                        return new uxd(19, yl4Var, bc5Var, cc5Var, context, looper);
                    case 17:
                        return new jee(457, yl4Var, bc5Var, cc5Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        yl4Var.getClass();
                        ((xp) obj).getClass();
                        return new drf(380, yl4Var, bc5Var, cc5Var, context, looper);
                }
            case 7:
                return new mvd(context, looper, yl4Var, (lvd) obj, bc5Var, cc5Var);
            case 9:
                return new nvd(context, looper, yl4Var, (GoogleSignInOptions) obj, bc5Var, cc5Var);
            case 10:
                return new eef(40, yl4Var, bc5Var, cc5Var, context, looper);
            case 12:
                uad uadVar = (uad) obj;
                if (uadVar == null) {
                    uadVar = new uad(new q20());
                }
                return new jxd(uadVar.a, yl4Var, bc5Var, cc5Var, context, looper);
            case 13:
                jg1 jg1Var = (jg1) obj;
                rjf.i(jg1Var, "Setting the API options is required.");
                return new o8g(context, looper, yl4Var, jg1Var.a, jg1Var.c, jg1Var.d, bc5Var, cc5Var);
            case 16:
                jg1 jg1Var2 = (jg1) obj;
                rjf.i(jg1Var2, "Setting the API options is required.");
                return new b8g(context, looper, yl4Var, jg1Var2.a, jg1Var2.b, jg1Var2.c, bc5Var, cc5Var);
            case 18:
                return new obf(yl4Var, bc5Var, cc5Var, context, looper);
            case 20:
                return new jwf(v28.q2, yl4Var, bc5Var, cc5Var, context, looper);
            case 21:
                return new zxd(yl4Var, bc5Var, cc5Var, context, looper);
            case 22:
                return new tyf(v28.d2, yl4Var, bc5Var, cc5Var, context, looper);
        }
    }
}
