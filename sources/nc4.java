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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class nc4 extends w25 implements ca9 {
    public static final yn l = new yn("Fido.FIDO2_API", new ru5(22), new wn());
    public static final yn m = new yn("IdentityCredentials.API", new ru5(0), new wn());
    public static final yn n = new yn("ClientNotification.API", new ru5(5), new wn());
    public static final yn o = new yn("ClientTelemetry.API", new ru5(6), new wn());
    public static final yn p = new yn("ModuleInstall.API", new ru5(4), new wn());
    public static final yn q = new yn("SmsRetriever.API", new ru5(11), new wn());
    public static final yn r = new yn("LocationServices.API", new ru5(14), new wn());
    public static final yn s = new yn("RecaptchaBase.API", new ru5(19), new wn());
    public static final yn t = new yn("CloudMessaging.API", new ru5(17), new wn());
    public static final yn u = new yn("CastApi.API", new ru5(20), new wn());
    public static byte v = 1;

    public nc4(Context context, v25 v25Var) {
        super(context, f2d.a, e2d.a, v25Var);
    }

    public final Task f(gy7... gy7VarArr) {
        boolean z = false;
        x1f.a("Please provide at least one OptionalModuleApi.", gy7VarArr.length > 0);
        for (gy7 gy7Var : gy7VarArr) {
            x1f.i(gy7Var, "Requested API must not be null.");
        }
        eo b = eo.b(Arrays.asList(gy7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new hk7(0, true));
        }
        apb b2 = bpb.b();
        b2.c = new ga4[]{mod.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new qob(this, b, z, (byte) 8);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        apb b = bpb.b();
        b.c = new ga4[]{bpd.a};
        b.a = new osd((Object) getCredentialRequest, (byte) 6);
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
        vn vnVar = this.e;
        Context context = this.a;
        if (i == 2) {
            red.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = red.a(context, (GoogleSignInOptions) vnVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return red.a(context, (GoogleSignInOptions) vnVar);
        }
        red.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = red.a(context, (GoogleSignInOptions) vnVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(npb npbVar) {
        apb b = bpb.b();
        b.c = new ga4[]{lod.a};
        b.b = false;
        b.a = new jc9(npbVar, (byte) 24);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, g35 g35Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            x1f.i(looper, "invalid null looper");
        }
        eb6 z = eo3.z(looper, g35Var, g35.class.getSimpleName());
        px pxVar = new px(this, z);
        qob qobVar = new qob(pxVar, locationRequest, false, (byte) 12);
        ae9 ae9Var = new ae9();
        ae9Var.e = true;
        ae9Var.a = qobVar;
        ae9Var.b = pxVar;
        ae9Var.c = z;
        ae9Var.f = (short) 2436;
        b(ae9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        red.a.a("Signing out", new Object[0]);
        red.b(this.a);
        hcd hcdVar = this.i;
        if (z) {
            BasePendingResult e7bVar = new e7b(hcdVar, b);
            e7bVar.a(Status.e);
            basePendingResult = e7bVar;
        } else {
            ped pedVar = new ped(hcdVar, (byte) 0);
            hcdVar.b.d(1, pedVar);
            basePendingResult = pedVar;
        }
        return mmd.a(basePendingResult, new mof((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            x25 x25Var = x25.e;
            int c = x25Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (x25Var.a(c, context, null) != null || du3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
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
        apb b = bpb.b();
        b.a = new osd(this, strArr);
        b.c = new ga4[]{wod.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}
