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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ae4 extends k55 implements pd9 {
    public static final zo l = new zo("Fido.FIDO2_API", new ex5(22), new xo());
    public static final zo m = new zo("IdentityCredentials.API", new ex5(0), new xo());
    public static final zo n = new zo("ClientNotification.API", new ex5(5), new xo());
    public static final zo o = new zo("ClientTelemetry.API", new ex5(6), new xo());
    public static final zo p = new zo("ModuleInstall.API", new ex5(4), new xo());
    public static final zo q = new zo("SmsRetriever.API", new ex5(11), new xo());
    public static final zo r = new zo("LocationServices.API", new ex5(14), new xo());
    public static final zo s = new zo("RecaptchaBase.API", new ex5(19), new xo());
    public static final zo t = new zo("CloudMessaging.API", new ex5(17), new xo());
    public static final zo u = new zo("CastApi.API", new ex5(20), new xo());
    public static byte v = 1;

    public ae4(Context context, j55 j55Var) {
        super(context, v5d.a, u5d.a, j55Var);
    }

    public final Task f(q18... q18VarArr) {
        boolean z = false;
        o5f.a("Please provide at least one OptionalModuleApi.", q18VarArr.length > 0);
        for (q18 q18Var : q18VarArr) {
            o5f.i(q18Var, "Requested API must not be null.");
        }
        ep b = ep.b(Arrays.asList(q18VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new xm7(0, true));
        }
        isb b2 = jsb.b();
        b2.c = new ib4[]{yrd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new vec(this, b, z, (byte) 9);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        isb b = jsb.b();
        b.c = new ib4[]{nsd.a};
        b.a = new awd((Object) getCredentialRequest, (byte) 6);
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
        wo woVar = this.e;
        Context context = this.a;
        if (i == 2) {
            eid.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = eid.a(context, (GoogleSignInOptions) woVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return eid.a(context, (GoogleSignInOptions) woVar);
        }
        eid.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = eid.a(context, (GoogleSignInOptions) woVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(wsb wsbVar) {
        isb b = jsb.b();
        b.c = new ib4[]{xrd.a};
        b.b = false;
        b.a = new sm9((Object) wsbVar, (byte) 22);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, u55 u55Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            o5f.i(looper, "invalid null looper");
        }
        td6 Z = cv4.Z(looper, u55Var, u55.class.getSimpleName());
        oy oyVar = new oy(this, Z);
        vec vecVar = new vec(oyVar, locationRequest, false, (byte) 12);
        jh9 jh9Var = new jh9();
        jh9Var.e = true;
        jh9Var.a = vecVar;
        jh9Var.b = oyVar;
        jh9Var.c = Z;
        jh9Var.f = (short) 2436;
        b(jh9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        eid.a.a("Signing out", new Object[0]);
        eid.b(this.a);
        tfd tfdVar = this.i;
        if (z) {
            BasePendingResult pabVar = new pab(tfdVar, b);
            pabVar.a(Status.e);
            basePendingResult = pabVar;
        } else {
            cid cidVar = new cid(tfdVar, (byte) 0);
            tfdVar.b.d(1, cidVar);
            basePendingResult = cidVar;
        }
        return zpd.a(basePendingResult, new zrf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            l55 l55Var = l55.e;
            int c = l55Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (l55Var.a(c, context, null) != null || hv3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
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
        isb b = jsb.b();
        b.a = new awd(this, strArr);
        b.c = new ib4[]{isd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}
