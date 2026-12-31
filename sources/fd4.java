// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fd4 extends z45 implements aa9 {
    public static final op l = new op("Fido.FIDO2_API", new iv5(22), new mp());
    public static final op m = new op("IdentityCredentials.API", new iv5(0), new mp());
    public static final op n = new op("ClientNotification.API", new iv5(5), new mp());
    public static final op o = new op("ClientTelemetry.API", new iv5(6), new mp());
    public static final op p = new op("ModuleInstall.API", new iv5(4), new mp());
    public static final op q = new op("SmsRetriever.API", new iv5(11), new mp());
    public static final op r = new op("LocationServices.API", new iv5(14), new mp());
    public static final op s = new op("RecaptchaBase.API", new iv5(19), new mp());
    public static final op t = new op("CloudMessaging.API", new iv5(17), new mp());
    public static final op u = new op("CastApi.API", new iv5(20), new mp());
    public static byte v = 1;

    public fd4(Context context, y45 y45Var) {
        super(context, v5g.a, u5g.a, y45Var);
    }

    public final Task f(a08... a08VarArr) {
        z6i.a("Please provide at least one OptionalModuleApi.", a08VarArr.length > 0);
        for (a08 a08Var : a08VarArr) {
            z6i.i(a08Var, "Requested API must not be null.");
        }
        tp b = tp.b(Arrays.asList(a08VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new ik7(0, true));
        }
        wqe b2 = xqe.b();
        b2.c = new sa4[]{wrg.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new k49(this, b, (byte) 25);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        wqe b = xqe.b();
        b.c = new sa4[]{dvg.a};
        b.a = new w6b((Object) getCredentialRequest, (byte) 21);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 == 0) {
            throw null;
        }
        lp lpVar = this.e;
        Context context = this.a;
        if (i == 2) {
            cig.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = cig.a(context, (GoogleSignInOptions) lpVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return cig.a(context, (GoogleSignInOptions) lpVar);
        }
        cig.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = cig.a(context, (GoogleSignInOptions) lpVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(fre freVar) {
        wqe b = xqe.b();
        b.c = new sa4[]{urg.a};
        b.b = false;
        b.a = new y6g((Object) freVar, (byte) 2);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, j55 j55Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            z6i.i(looper, "invalid null looper");
        }
        lb6 j = bn3.j(looper, j55Var, j55.class.getSimpleName());
        yy yyVar = new yy(this, j);
        k49 k49Var = new k49(yyVar, locationRequest, (byte) 29);
        td9 td9Var = new td9();
        td9Var.e = true;
        td9Var.a = k49Var;
        td9Var.b = yyVar;
        td9Var.c = j;
        td9Var.f = (short) 2436;
        b(td9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        cig.a.a("Signing out", new Object[0]);
        cig.b(this.a);
        rfg rfgVar = this.i;
        if (z) {
            BasePendingResult y4bVar = new y4b(rfgVar, b);
            y4bVar.a(Status.e);
            basePendingResult = y4bVar;
        } else {
            aig aigVar = new aig(rfgVar, (byte) 0);
            rfgVar.b.d(1, aigVar);
            basePendingResult = aigVar;
        }
        return zpg.a(basePendingResult, new ulf());
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            a55 a55Var = a55.e;
            int c = a55Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (a55Var.a(c, context, null) != null || vu3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                b = 2;
                v = (byte) 2;
            } else {
                b = 3;
                v = (byte) 3;
            }
        }
        return b;
    }

    public final Task m(String[] strArr) {
        wqe b = xqe.b();
        b.a = new ina(this, strArr);
        b.c = new sa4[]{lsg.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}
