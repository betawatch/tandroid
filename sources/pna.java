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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pna extends w45 {
    public final boolean F;
    public final xf4 G;
    public final Bundle H;
    public final Integer I;

    public pna(Context context, Looper looper, xf4 xf4Var, Bundle bundle, c55 c55Var, d55 d55Var) {
        super(44, xf4Var, c55Var, d55Var, context, looper);
        this.F = true;
        this.G = xf4Var;
        this.H = bundle;
        this.I = (Integer) xf4Var.h;
    }

    public final void B(teg tegVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? q7b.a(this.h).b() : null;
            Integer num = this.I;
            z6i.h(num);
            ehg ehgVar = new ehg(2, account, num.intValue(), b);
            mgg mggVar = (mgg) k();
            rgg rggVar = new rgg(1, ehgVar);
            Parcel c = mggVar.c();
            yfg.b(c, rggVar);
            yfg.c(c, tegVar);
            mggVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                tegVar.U(new xgg(1, new gt2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // bi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof mgg ? (mgg) queryLocalInterface : new mgg(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // bi0
    public final Bundle h() {
        xf4 xf4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) xf4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) xf4Var.a);
        }
        return bundle;
    }

    @Override // bi0
    public final int i() {
        return 12451000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // bi0
    public final boolean w() {
        return this.F;
    }
}
