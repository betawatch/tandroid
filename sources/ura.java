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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ura extends w35 {
    public final boolean F;
    public final jg4 G;
    public final Bundle H;
    public final Integer I;

    public ura(Context context, Looper looper, jg4 jg4Var, Bundle bundle, d45 d45Var, e45 e45Var) {
        super(44, jg4Var, d45Var, e45Var, context, looper);
        this.F = true;
        this.G = jg4Var;
        this.H = bundle;
        this.I = (Integer) jg4Var.h;
    }

    public final void B(wdd wddVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? hcb.a(this.h).b() : null;
            Integer num = this.I;
            n4f.h(num);
            hgd hgdVar = new hgd(2, account, num.intValue(), b);
            ofd ofdVar = (ofd) k();
            tfd tfdVar = new tfd(1, hgdVar);
            Parcel c = ofdVar.c();
            bfd.b(c, tfdVar);
            bfd.c(c, wddVar);
            ofdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                wddVar.U(new zfd(1, new su2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof ofd ? (ofd) queryLocalInterface : new ofd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // gh0
    public final Bundle h() {
        jg4 jg4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) jg4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) jg4Var.a);
        }
        return bundle;
    }

    @Override // gh0
    public final int i() {
        return 12451000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // gh0
    public final boolean w() {
        return this.F;
    }
}
