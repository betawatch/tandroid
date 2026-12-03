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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class oqa extends o35 {
    public final boolean F;
    public final ag4 G;
    public final Bundle H;
    public final Integer I;

    public oqa(Context context, Looper looper, ag4 ag4Var, Bundle bundle, v35 v35Var, w35 w35Var) {
        super(44, ag4Var, v35Var, w35Var, context, looper);
        this.F = true;
        this.G = ag4Var;
        this.H = bundle;
        this.I = (Integer) ag4Var.h;
    }

    public final void B(hcd hcdVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? vab.a(this.h).b() : null;
            Integer num = this.I;
            u2f.h(num);
            red redVar = new red(2, account, num.intValue(), b);
            zdd zddVar = (zdd) k();
            eed eedVar = new eed(1, redVar);
            Parcel c = zddVar.c();
            mdd.b(c, eedVar);
            mdd.c(c, hcdVar);
            zddVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                hcdVar.U(new ked(1, new su2(8, null, null), null));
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
        return queryLocalInterface instanceof zdd ? (zdd) queryLocalInterface : new zdd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // gh0
    public final Bundle h() {
        ag4 ag4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) ag4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) ag4Var.a);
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
