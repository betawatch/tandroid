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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lua extends b65 {
    public final boolean F;
    public final hh4 G;
    public final Bundle H;
    public final Integer I;

    public lua(Context context, Looper looper, hh4 hh4Var, Bundle bundle, i65 i65Var, j65 j65Var) {
        super(44, hh4Var, i65Var, j65Var, context, looper);
        this.F = true;
        this.G = hh4Var;
        this.H = bundle;
        this.I = (Integer) hh4Var.h;
    }

    public final void B(tgd tgdVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? bfb.a(this.h).b() : null;
            Integer num = this.I;
            n7f.h(num);
            fjd fjdVar = new fjd(2, account, num.intValue(), b);
            lid lidVar = (lid) k();
            qid qidVar = new qid(1, fjdVar);
            Parcel c = lidVar.c();
            yhd.b(c, qidVar);
            yhd.c(c, tgdVar);
            lidVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                tgdVar.U(new wid(1, new mv2(8, null, null), null));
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
        return queryLocalInterface instanceof lid ? (lid) queryLocalInterface : new lid(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // rh0
    public final Bundle h() {
        hh4 hh4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) hh4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) hh4Var.a);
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
