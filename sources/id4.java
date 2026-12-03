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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class id4 extends q35 implements sa9 {
    public static final mo l = new mo("Fido.FIDO2_API", new lv5(22), new ko());
    public static final mo m = new mo("IdentityCredentials.API", new lv5(0), new ko());
    public static final mo n = new mo("ClientNotification.API", new lv5(5), new ko());
    public static final mo o = new mo("ClientTelemetry.API", new lv5(6), new ko());
    public static final mo p = new mo("ModuleInstall.API", new lv5(4), new ko());
    public static final mo q = new mo("SmsRetriever.API", new lv5(11), new ko());
    public static final mo r = new mo("LocationServices.API", new lv5(14), new ko());
    public static final mo s = new mo("RecaptchaBase.API", new lv5(19), new ko());
    public static final mo t = new mo("CloudMessaging.API", new lv5(17), new ko());
    public static final mo u = new mo("CastApi.API", new lv5(20), new ko());
    public static byte v = 1;

    public id4(Context context, p35 p35Var) {
        super(context, d3d.a, c3d.a, p35Var);
    }

    public final Task f(vy7... vy7VarArr) {
        boolean z = false;
        u2f.a("Please provide at least one OptionalModuleApi.", vy7VarArr.length > 0);
        for (vy7 vy7Var : vy7VarArr) {
            u2f.i(vy7Var, "Requested API must not be null.");
        }
        ro b = ro.b(Arrays.asList(vy7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new zk7(0, true));
        }
        spb b2 = tpb.b();
        b2.c = new ab4[]{lpd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new pib(this, b, z, (byte) 11);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        spb b = tpb.b();
        b.c = new ab4[]{aqd.a};
        b.a = new mhe((Object) getCredentialRequest, (byte) 3);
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
        jo joVar = this.e;
        Context context = this.a;
        if (i == 2) {
            qfd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = qfd.a(context, (GoogleSignInOptions) joVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return qfd.a(context, (GoogleSignInOptions) joVar);
        }
        qfd.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = qfd.a(context, (GoogleSignInOptions) joVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(fqb fqbVar) {
        spb b = tpb.b();
        b.c = new ab4[]{kpd.a};
        b.b = false;
        b.a = new xt8(fqbVar, (byte) 29);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, a45 a45Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            u2f.i(looper, "invalid null looper");
        }
        xb6 C = zo3.C(looper, a45Var, a45.class.getSimpleName());
        dy dyVar = new dy(this, C);
        pib pibVar = new pib(dyVar, locationRequest, false, (byte) 14);
        pe9 pe9Var = new pe9();
        pe9Var.e = true;
        pe9Var.a = pibVar;
        pe9Var.b = dyVar;
        pe9Var.c = C;
        pe9Var.f = (short) 2436;
        b(pe9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        qfd.a.a("Signing out", new Object[0]);
        qfd.b(this.a);
        fdd fddVar = this.i;
        if (z) {
            BasePendingResult w7bVar = new w7b(fddVar, b);
            w7bVar.a(Status.e);
            basePendingResult = w7bVar;
        } else {
            ofd ofdVar = new ofd(fddVar, (byte) 0);
            fddVar.b.d(1, ofdVar);
            basePendingResult = ofdVar;
        }
        return lnd.a(basePendingResult, new lpf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            r35 r35Var = r35.e;
            int c = r35Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (r35Var.a(c, context, null) != null || xu3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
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
        spb b = tpb.b();
        b.a = new mhe(this, strArr);
        b.c = new ab4[]{vpd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}
