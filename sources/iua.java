// default package

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class iua extends y55 {
    public final boolean F;
    public final gh4 G;
    public final Bundle H;
    public final Integer I;

    public iua(Context context, Looper looper, gh4 gh4Var, Bundle bundle, f65 f65Var, g65 g65Var) {
        super(44, gh4Var, f65Var, g65Var, context, looper);
        this.F = true;
        this.G = gh4Var;
        this.H = bundle;
        this.I = (Integer) gh4Var.h;
    }

    public final void B(pgd pgdVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? yeb.a(this.h).b() : null;
            Integer num = this.I;
            j7f.h(num);
            bjd bjdVar = new bjd(2, account, num.intValue(), b);
            hid hidVar = (hid) k();
            mid midVar = new mid(1, bjdVar);
            Parcel c = hidVar.c();
            uhd.b(c, midVar);
            uhd.c(c, pgdVar);
            hidVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                pgdVar.U(new sid(1, new mv2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof hid ? (hid) queryLocalInterface : new hid(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // rh0
    public final Bundle h() {
        gh4 gh4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) gh4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) gh4Var.a);
        }
        return bundle;
    }

    @Override // rh0
    public final int i() {
        return 12451000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // rh0
    public final boolean w() {
        return this.F;
    }
}
