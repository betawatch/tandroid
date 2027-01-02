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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mb4 extends d35 implements k69 {
    public static final op l = new op("Fido.FIDO2_API", new jt5(22), new mp());
    public static final op m = new op("IdentityCredentials.API", new jt5(0), new mp());
    public static final op n = new op("ClientNotification.API", new jt5(5), new mp());
    public static final op o = new op("ClientTelemetry.API", new jt5(6), new mp());
    public static final op p = new op("ModuleInstall.API", new jt5(4), new mp());
    public static final op q = new op("SmsRetriever.API", new jt5(11), new mp());
    public static final op r = new op("LocationServices.API", new jt5(14), new mp());
    public static final op s = new op("RecaptchaBase.API", new jt5(19), new mp());
    public static final op t = new op("CloudMessaging.API", new jt5(17), new mp());
    public static final op u = new op("CastApi.API", new jt5(20), new mp());
    public static byte v = 1;

    public mb4(Context context, c35 c35Var) {
        super(context, r5g.a, q5g.a, c35Var);
    }

    public final Task f(kx7... kx7VarArr) {
        boolean z = false;
        c7i.a("Please provide at least one OptionalModuleApi.", kx7VarArr.length > 0);
        for (kx7 kx7Var : kx7VarArr) {
            c7i.i(kx7Var, "Requested API must not be null.");
        }
        tp b = tp.b(Arrays.asList(kx7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new th7(0, true));
        }
        bre b2 = cre.b();
        b2.c = new a94[]{prg.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new ubg(this, b, z, (byte) 3);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        bre b = cre.b();
        b.c = new a94[]{wug.a};
        b.a = new pqf((Object) getCredentialRequest, (byte) 14);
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
            xhg.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = xhg.a(context, (GoogleSignInOptions) lpVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return xhg.a(context, (GoogleSignInOptions) lpVar);
        }
        xhg.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = xhg.a(context, (GoogleSignInOptions) lpVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(kre kreVar) {
        bre b = cre.b();
        b.c = new a94[]{nrg.a};
        b.b = false;
        b.a = new pcb(kreVar, (byte) 9);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, n35 n35Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            c7i.i(looper, "invalid null looper");
        }
        i96 F = ya3.F(looper, n35Var, n35.class.getSimpleName());
        xy xyVar = new xy(this, F);
        ubg ubgVar = new ubg(xyVar, locationRequest, false, (byte) 7);
        aa9 aa9Var = new aa9();
        aa9Var.e = true;
        aa9Var.a = ubgVar;
        aa9Var.b = xyVar;
        aa9Var.c = F;
        aa9Var.f = (short) 2436;
        b(aa9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        xhg.a.a("Signing out", new Object[0]);
        xhg.b(this.a);
        nfg nfgVar = this.i;
        if (z) {
            BasePendingResult yzaVar = new yza(nfgVar, b);
            yzaVar.a(Status.e);
            basePendingResult = yzaVar;
        } else {
            vhg vhgVar = new vhg(nfgVar, (byte) 0);
            nfgVar.b.d(1, vhgVar);
            basePendingResult = vhgVar;
        }
        return spg.a(basePendingResult, new ulf());
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            e35 e35Var = e35.e;
            int c = e35Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (e35Var.a(c, context, null) != null || lt3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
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
        bre b = cre.b();
        b.a = new abb(this, strArr);
        b.c = new a94[]{esg.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}
