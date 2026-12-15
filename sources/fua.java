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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fua extends w55 {
    public final boolean F;
    public final eh4 G;
    public final Bundle H;
    public final Integer I;

    public fua(Context context, Looper looper, eh4 eh4Var, Bundle bundle, d65 d65Var, e65 e65Var) {
        super(44, eh4Var, d65Var, e65Var, context, looper);
        this.F = true;
        this.G = eh4Var;
        this.H = bundle;
        this.I = (Integer) eh4Var.h;
    }

    public final void B(ggd ggdVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? ueb.a(this.h).b() : null;
            Integer num = this.I;
            z6f.h(num);
            sid sidVar = new sid(2, account, num.intValue(), b);
            yhd yhdVar = (yhd) k();
            did didVar = new did(1, sidVar);
            Parcel c = yhdVar.c();
            lhd.b(c, didVar);
            lhd.c(c, ggdVar);
            yhdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                ggdVar.U(new jid(1, new mv2(8, null, null), null));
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
        return queryLocalInterface instanceof yhd ? (yhd) queryLocalInterface : new yhd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // rh0
    public final Bundle h() {
        eh4 eh4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) eh4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) eh4Var.a);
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
