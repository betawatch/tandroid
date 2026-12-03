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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jd4 extends s35 implements ua9 {
    public static final no l = new no("Fido.FIDO2_API", new nv5(22), new lo());
    public static final no m = new no("IdentityCredentials.API", new nv5(0), new lo());
    public static final no n = new no("ClientNotification.API", new nv5(5), new lo());
    public static final no o = new no("ClientTelemetry.API", new nv5(6), new lo());
    public static final no p = new no("ModuleInstall.API", new nv5(4), new lo());
    public static final no q = new no("SmsRetriever.API", new nv5(11), new lo());
    public static final no r = new no("LocationServices.API", new nv5(14), new lo());
    public static final no s = new no("RecaptchaBase.API", new nv5(19), new lo());
    public static final no t = new no("CloudMessaging.API", new nv5(17), new lo());
    public static final no u = new no("CastApi.API", new nv5(20), new lo());
    public static byte v = 1;

    public jd4(Context context, r35 r35Var) {
        super(context, e3d.a, d3d.a, r35Var);
    }

    public final Task f(wy7... wy7VarArr) {
        boolean z = false;
        u2f.a("Please provide at least one OptionalModuleApi.", wy7VarArr.length > 0);
        for (wy7 wy7Var : wy7VarArr) {
            u2f.i(wy7Var, "Requested API must not be null.");
        }
        so b = so.b(Arrays.asList(wy7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new al7(0, true));
        }
        tpb b2 = upb.b();
        b2.c = new bb4[]{lpd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new qib(this, b, z, (byte) 11);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        tpb b = upb.b();
        b.c = new bb4[]{aqd.a};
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
        ko koVar = this.e;
        Context context = this.a;
        if (i == 2) {
            qfd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = qfd.a(context, (GoogleSignInOptions) koVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return qfd.a(context, (GoogleSignInOptions) koVar);
        }
        qfd.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = qfd.a(context, (GoogleSignInOptions) koVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(gqb gqbVar) {
        tpb b = upb.b();
        b.c = new bb4[]{kpd.a};
        b.b = false;
        b.a = new yt8(gqbVar, (byte) 29);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, c45 c45Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            u2f.i(looper, "invalid null looper");
        }
        zb6 C = ap3.C(looper, c45Var, c45.class.getSimpleName());
        ey eyVar = new ey(this, C);
        qib qibVar = new qib(eyVar, locationRequest, false, (byte) 14);
        qe9 qe9Var = new qe9();
        qe9Var.e = true;
        qe9Var.a = qibVar;
        qe9Var.b = eyVar;
        qe9Var.c = C;
        qe9Var.f = (short) 2436;
        b(qe9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        qfd.a.a("Signing out", new Object[0]);
        qfd.b(this.a);
        fdd fddVar = this.i;
        if (z) {
            BasePendingResult x7bVar = new x7b(fddVar, b);
            x7bVar.a(Status.e);
            basePendingResult = x7bVar;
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
            t35 t35Var = t35.e;
            int c = t35Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (t35Var.a(c, context, null) != null || yu3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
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
        tpb b = upb.b();
        b.a = new mhe(this, strArr);
        b.c = new bb4[]{vpd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}
