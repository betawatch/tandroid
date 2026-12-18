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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class di4 extends ta5 implements jl9 {
    public static final bp l = new bp("Fido.FIDO2_API", new g36(22), new zo());
    public static final bp m = new bp("IdentityCredentials.API", new g36(0), new zo());
    public static final bp n = new bp("ClientNotification.API", new g36(5), new zo());
    public static final bp o = new bp("ClientTelemetry.API", new g36(6), new zo());
    public static final bp p = new bp("ModuleInstall.API", new g36(4), new zo());
    public static final bp q = new bp("SmsRetriever.API", new g36(11), new zo());
    public static final bp r = new bp("LocationServices.API", new g36(14), new zo());
    public static final bp s = new bp("RecaptchaBase.API", new g36(19), new zo());
    public static final bp t = new bp("CloudMessaging.API", new g36(17), new zo());
    public static final bp u = new bp("CastApi.API", new g36(20), new zo());
    public static byte v = 1;

    public di4(Context context, sa5 sa5Var) {
        super(context, aid.a, zhd.a, sa5Var);
    }

    public final Task f(z88... z88VarArr) {
        mif.a("Please provide at least one OptionalModuleApi.", z88VarArr.length > 0);
        for (z88 z88Var : z88VarArr) {
            mif.i(z88Var, "Requested API must not be null.");
        }
        gp b = gp.b(Arrays.asList(z88VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new et7(0, true));
        }
        e2c b2 = f2c.b();
        b2.c = new lf4[]{g4e.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new iga(this, b, (byte) 16);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        e2c b = f2c.b();
        b.c = new lf4[]{y4e.a};
        b.a = new zzb((Object) getCredentialRequest, (byte) 19);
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
        yo yoVar = this.e;
        Context context = this.a;
        if (i == 2) {
            rud.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = rud.a(context, (GoogleSignInOptions) yoVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return rud.a(context, (GoogleSignInOptions) yoVar);
        }
        rud.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = rud.a(context, (GoogleSignInOptions) yoVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(p2c p2cVar) {
        e2c b = f2c.b();
        b.c = new lf4[]{d4e.a};
        b.b = false;
        b.a = new pf9((Object) p2cVar, (byte) 23);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, db5 db5Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            mif.i(looper, "invalid null looper");
        }
        xj6 o2 = kn4.o(looper, db5Var, db5.class.getSimpleName());
        ty tyVar = new ty(this, o2);
        iga igaVar = new iga(tyVar, locationRequest, (byte) 20);
        ep9 ep9Var = new ep9();
        ep9Var.e = true;
        ep9Var.a = igaVar;
        ep9Var.b = tyVar;
        ep9Var.c = o2;
        ep9Var.f = (short) 2436;
        b(ep9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        rud.a.a("Signing out", new Object[0]);
        rud.b(this.a);
        esd esdVar = this.i;
        if (z) {
            BasePendingResult wjbVar = new wjb(esdVar, b);
            wjbVar.a(Status.e);
            basePendingResult = wjbVar;
        } else {
            pud pudVar = new pud(esdVar, (byte) 0);
            esdVar.b.d(1, pudVar);
            basePendingResult = pudVar;
        }
        return g2e.a(basePendingResult, new qtd());
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            ua5 ua5Var = ua5.e;
            int c = ua5Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (ua5Var.a(c, context, null) != null || jy3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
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
        e2c b = f2c.b();
        b.a = new zzb(this, strArr);
        b.c = new lf4[]{r4e.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}
