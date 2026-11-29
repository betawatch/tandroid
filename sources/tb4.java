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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tb4 extends z15 implements z79 {
    public static final ap l = new ap("Fido.FIDO2_API", new mt5(22), new yo());
    public static final ap m = new ap("IdentityCredentials.API", new mt5(0), new yo());
    public static final ap n = new ap("ClientNotification.API", new mt5(5), new yo());
    public static final ap o = new ap("ClientTelemetry.API", new mt5(6), new yo());
    public static final ap p = new ap("ModuleInstall.API", new mt5(4), new yo());
    public static final ap q = new ap("SmsRetriever.API", new mt5(11), new yo());
    public static final ap r = new ap("LocationServices.API", new mt5(14), new yo());
    public static final ap s = new ap("RecaptchaBase.API", new mt5(19), new yo());
    public static final ap t = new ap("CloudMessaging.API", new mt5(17), new yo());
    public static final ap u = new ap("CastApi.API", new mt5(20), new yo());
    public static byte v = 1;

    public tb4(Context context, y15 y15Var) {
        super(context, vzc.a, uzc.a, y15Var);
    }

    public final Task f(dw7... dw7VarArr) {
        boolean z = false;
        hze.a("Please provide at least one OptionalModuleApi.", dw7VarArr.length > 0);
        for (dw7 dw7Var : dw7VarArr) {
            hze.i(dw7Var, "Requested API must not be null.");
        }
        fp b = fp.b(Arrays.asList(dw7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new zi7(0, true));
        }
        xmb b2 = ymb.b();
        b2.c = new da4[]{amd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new nmb(this, b, z, (byte) 8);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        xmb b = ymb.b();
        b.c = new da4[]{pmd.a};
        b.a = new u6e((Object) getCredentialRequest, (byte) 4);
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
        xo xoVar = this.e;
        Context context = this.a;
        if (i == 2) {
            icd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = icd.a(context, (GoogleSignInOptions) xoVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return icd.a(context, (GoogleSignInOptions) xoVar);
        }
        icd.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = icd.a(context, (GoogleSignInOptions) xoVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(jnb jnbVar) {
        xmb b = ymb.b();
        b.c = new da4[]{wld.a};
        b.b = false;
        b.a = new dr8(jnbVar, (byte) 29);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, j25 j25Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            hze.i(looper, "invalid null looper");
        }
        y96 I = a54.I(looper, j25Var, j25.class.getSimpleName());
        ry ryVar = new ry(this, I);
        nmb nmbVar = new nmb(ryVar, locationRequest, false, (byte) 12);
        yb9 yb9Var = new yb9();
        yb9Var.e = true;
        yb9Var.a = nmbVar;
        yb9Var.b = ryVar;
        yb9Var.c = I;
        yb9Var.f = (short) 2436;
        b(yb9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        icd.a.a("Signing out", new Object[0]);
        icd.b(this.a);
        x9d x9dVar = this.i;
        if (z) {
            BasePendingResult y4bVar = new y4b(x9dVar, b);
            y4bVar.a(Status.e);
            basePendingResult = y4bVar;
        } else {
            gcd gcdVar = new gcd(x9dVar, (byte) 0);
            x9dVar.b.d(1, gcdVar);
            basePendingResult = gcdVar;
        }
        return zjd.a(basePendingResult, new dmf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            a25 a25Var = a25.e;
            int c = a25Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (a25Var.a(c, context, null) != null || eu3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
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
        xmb b = ymb.b();
        b.a = new u6e(this, strArr);
        b.c = new da4[]{kmd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}
