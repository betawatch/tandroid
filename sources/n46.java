// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n46 {
    public final /* synthetic */ byte a;

    public /* synthetic */ n46(byte b) {
        this.a = b;
    }

    public final yb5 a(Context context, Looper looper, am4 am4Var, Object obj, ec5 ec5Var, fc5 fc5Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = am4Var.f;
                Integer num = (Integer) am4Var.h;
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
                return new t3b(context, looper, am4Var, bundle, ec5Var, fc5Var);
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
                        am4Var.getClass();
                        ((xp) obj).getClass();
                        return new ny5(j38.W5, am4Var, ec5Var, fc5Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        am4Var.getClass();
                        ((xp) obj).getClass();
                        return new etd(429, am4Var, ec5Var, fc5Var, context, looper);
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
                        return new jwd(j38.e5, am4Var, ec5Var, fc5Var, context, looper);
                    case 5:
                        return new iud(449, am4Var, ec5Var, fc5Var, context, looper);
                    case 6:
                        return new ewd(context, looper, am4Var, (r4c) obj, ec5Var, fc5Var);
                    case 8:
                        return new owd(am4Var, ec5Var, fc5Var, context, looper);
                    case 11:
                        return new m9g(j38.J1, am4Var, ec5Var, fc5Var, context, looper);
                    case 14:
                        return new ige(am4Var, ec5Var, fc5Var, context, looper);
                    case 15:
                        return new dzd(19, am4Var, ec5Var, fc5Var, context, looper);
                    case 17:
                        return new sfe(457, am4Var, ec5Var, fc5Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        am4Var.getClass();
                        ((xp) obj).getClass();
                        return new msf(380, am4Var, ec5Var, fc5Var, context, looper);
                }
            case 7:
                return new vwd(context, looper, am4Var, (uwd) obj, ec5Var, fc5Var);
            case 9:
                return new wwd(context, looper, am4Var, (GoogleSignInOptions) obj, ec5Var, fc5Var);
            case 10:
                return new nff(40, am4Var, ec5Var, fc5Var, context, looper);
            case 12:
                ecd ecdVar = (ecd) obj;
                if (ecdVar == null) {
                    ecdVar = new ecd(new q20());
                }
                return new syd(ecdVar.a, am4Var, ec5Var, fc5Var, context, looper);
            case 13:
                lg1 lg1Var = (lg1) obj;
                zkf.i(lg1Var, "Setting the API options is required.");
                return new x9g(context, looper, am4Var, lg1Var.a, lg1Var.c, lg1Var.d, ec5Var, fc5Var);
            case 16:
                lg1 lg1Var2 = (lg1) obj;
                zkf.i(lg1Var2, "Setting the API options is required.");
                return new k9g(context, looper, am4Var, lg1Var2.a, lg1Var2.b, lg1Var2.c, ec5Var, fc5Var);
            case 18:
                return new xcf(am4Var, ec5Var, fc5Var, context, looper);
            case 20:
                return new sxf(j38.q2, am4Var, ec5Var, fc5Var, context, looper);
            case 21:
                return new izd(am4Var, ec5Var, fc5Var, context, looper);
            case 22:
                return new c0g(j38.d2, am4Var, ec5Var, fc5Var, context, looper);
        }
    }
}
