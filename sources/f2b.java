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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f2b extends oa5 {
    public final boolean F;
    public final wk4 G;
    public final Bundle H;
    public final Integer I;

    public f2b(Context context, Looper looper, wk4 wk4Var, Bundle bundle, wa5 wa5Var, xa5 xa5Var) {
        super(44, wk4Var, wa5Var, xa5Var, context, looper);
        this.F = true;
        this.G = wk4Var;
        this.H = bundle;
        this.I = (Integer) wk4Var.h;
    }

    public final void B(frd frdVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? tmb.a(this.h).b() : null;
            Integer num = this.I;
            mif.h(num);
            std stdVar = new std(2, account, num.intValue(), b);
            ysd ysdVar = (ysd) k();
            dtd dtdVar = new dtd(1, stdVar);
            Parcel c = ysdVar.c();
            lsd.b(c, dtdVar);
            lsd.c(c, frdVar);
            ysdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                frdVar.U(new jtd(1, new sw2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // di0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof ysd ? (ysd) queryLocalInterface : new ysd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // di0
    public final Bundle h() {
        wk4 wk4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) wk4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) wk4Var.a);
        }
        return bundle;
    }

    @Override // di0
    public final int i() {
        return 12451000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // di0
    public final boolean w() {
        return this.F;
    }
}
