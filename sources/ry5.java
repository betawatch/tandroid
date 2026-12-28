// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ry5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ry5(byte b) {
        this.a = b;
    }

    public final p75 a(Context context, Looper looper, ai4 ai4Var, Object obj, w75 w75Var, x75 x75Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = ai4Var.f;
                Integer num = (Integer) ai4Var.h;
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
                return new nsa(context, looper, ai4Var, bundle, w75Var, x75Var);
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
                        ai4Var.getClass();
                        ((ip) obj).getClass();
                        return new ps5(yv7.W5, ai4Var, w75Var, x75Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        ai4Var.getClass();
                        ((ip) obj).getClass();
                        return new u2g(429, ai4Var, w75Var, x75Var, context, looper);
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
                        return new z5g(yv7.e5, ai4Var, w75Var, x75Var, context, looper);
                    case 5:
                        return new y3g(449, ai4Var, w75Var, x75Var, context, looper);
                    case 6:
                        return new t5g(context, looper, ai4Var, (ife) obj, w75Var, x75Var);
                    case 8:
                        return new d6g(ai4Var, w75Var, x75Var, context, looper);
                    case 11:
                        return new aji(yv7.J1, ai4Var, w75Var, x75Var, context, looper);
                    case 14:
                        return new vpg(ai4Var, w75Var, x75Var, context, looper);
                    case 15:
                        return new r8g(19, ai4Var, w75Var, x75Var, context, looper);
                    case 17:
                        return new fpg(457, ai4Var, w75Var, x75Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        ai4Var.getClass();
                        ((ip) obj).getClass();
                        return new a2i(380, ai4Var, w75Var, x75Var, context, looper);
                }
            case 7:
                return new k6g(context, looper, ai4Var, (j6g) obj, w75Var, x75Var);
            case 9:
                return new l6g(context, looper, ai4Var, (GoogleSignInOptions) obj, w75Var, x75Var);
            case 10:
                return new aph(40, ai4Var, w75Var, x75Var, context, looper);
            case 12:
                ylf ylfVar = (ylf) obj;
                if (ylfVar == null) {
                    ylfVar = new ylf(new z10());
                }
                return new g8g(ylfVar.a, ai4Var, w75Var, x75Var, context, looper);
            case 13:
                we1 we1Var = (we1) obj;
                dvh.i(we1Var, "Setting the API options is required.");
                return new lji(context, looper, ai4Var, we1Var.a, we1Var.c, we1Var.d, w75Var, x75Var);
            case 16:
                we1 we1Var2 = (we1) obj;
                dvh.i(we1Var2, "Setting the API options is required.");
                return new yii(context, looper, ai4Var, we1Var2.a, we1Var2.b, we1Var2.c, w75Var, x75Var);
            case 18:
                return new kmh(ai4Var, w75Var, x75Var, context, looper);
            case 20:
                return new g7i(yv7.q2, ai4Var, w75Var, x75Var, context, looper);
            case 21:
                return new w8g(ai4Var, w75Var, x75Var, context, looper);
            case 22:
                return new q9i(yv7.d2, ai4Var, w75Var, x75Var, context, looper);
        }
    }
}
