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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dta extends h55 {
    public final boolean F;
    public final rg4 G;
    public final Bundle H;
    public final Integer I;

    public dta(Context context, Looper looper, rg4 rg4Var, Bundle bundle, n55 n55Var, o55 o55Var) {
        super(44, rg4Var, n55Var, o55Var, context, looper);
        this.F = true;
        this.G = rg4Var;
        this.H = bundle;
        this.I = (Integer) rg4Var.h;
    }

    public final void B(ved vedVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? ndb.a(this.h).b() : null;
            Integer num = this.I;
            o5f.h(num);
            ghd ghdVar = new ghd(2, account, num.intValue(), b);
            ngd ngdVar = (ngd) k();
            sgd sgdVar = new sgd(1, ghdVar);
            Parcel c = ngdVar.c();
            agd.b(c, sgdVar);
            agd.c(c, vedVar);
            ngdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                vedVar.U(new ygd(1, new bv2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // qh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof ngd ? (ngd) queryLocalInterface : new ngd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // qh0
    public final Bundle h() {
        rg4 rg4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) rg4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) rg4Var.a);
        }
        return bundle;
    }

    @Override // qh0
    public final int i() {
        return 12451000;
    }

    @Override // qh0
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // qh0
    public final boolean w() {
        return this.F;
    }
}
