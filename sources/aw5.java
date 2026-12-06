// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aw5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ aw5(byte b) {
        this.a = b;
    }

    public final c45 a(Context context, Looper looper, ng4 ng4Var, Object obj, j45 j45Var, k45 k45Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = ng4Var.f;
                Integer num = (Integer) ng4Var.h;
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
                return new hsa(context, looper, ng4Var, bundle, j45Var, k45Var);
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
                        ng4Var.getClass();
                        ((oo) obj).getClass();
                        return new lq5(yt7.W5, ng4Var, j45Var, k45Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        ng4Var.getClass();
                        ((oo) obj).getClass();
                        return new ndd(429, ng4Var, j45Var, k45Var, context, looper);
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
                        return new qgd(yt7.e5, ng4Var, j45Var, k45Var, context, looper);
                    case 5:
                        return new red(449, ng4Var, j45Var, k45Var, context, looper);
                    case 6:
                        return new lgd(context, looper, ng4Var, (bsb) obj, j45Var, k45Var);
                    case 8:
                        return new vgd(ng4Var, j45Var, k45Var, context, looper);
                    case 11:
                        return new cuf(yt7.J1, ng4Var, j45Var, k45Var, context, looper);
                    case 14:
                        return new u0e(ng4Var, j45Var, k45Var, context, looper);
                    case 15:
                        return new njd(19, ng4Var, j45Var, k45Var, context, looper);
                    case 17:
                        return new d0e(457, ng4Var, j45Var, k45Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        ng4Var.getClass();
                        ((oo) obj).getClass();
                        return new cdf(380, ng4Var, j45Var, k45Var, context, looper);
                }
            case 7:
                return new chd(context, looper, ng4Var, (bhd) obj, j45Var, k45Var);
            case 9:
                return new dhd(context, looper, ng4Var, (GoogleSignInOptions) obj, j45Var, k45Var);
            case 10:
                return new b0f(40, ng4Var, j45Var, k45Var, context, looper);
            case 12:
                rwc rwcVar = (rwc) obj;
                if (rwcVar == null) {
                    rwcVar = new rwc(new h10());
                }
                return new zid(rwcVar.a, ng4Var, j45Var, k45Var, context, looper);
            case 13:
                me1 me1Var = (me1) obj;
                r4f.i(me1Var, "Setting the API options is required.");
                return new ouf(context, looper, ng4Var, me1Var.a, me1Var.c, me1Var.d, j45Var, k45Var);
            case 16:
                me1 me1Var2 = (me1) obj;
                r4f.i(me1Var2, "Setting the API options is required.");
                return new auf(context, looper, ng4Var, me1Var2.a, me1Var2.b, me1Var2.c, j45Var, k45Var);
            case 18:
                return new lxe(ng4Var, j45Var, k45Var, context, looper);
            case 20:
                return new hif(yt7.q2, ng4Var, j45Var, k45Var, context, looper);
            case 21:
                return new sjd(ng4Var, j45Var, k45Var, context, looper);
            case 22:
                return new skf(yt7.d2, ng4Var, j45Var, k45Var, context, looper);
        }
    }
}
