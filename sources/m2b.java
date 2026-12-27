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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m2b extends rb5 {
    public final boolean F;
    public final sl4 G;
    public final Bundle H;
    public final Integer I;

    public m2b(Context context, Looper looper, sl4 sl4Var, Bundle bundle, xb5 xb5Var, yb5 yb5Var) {
        super(44, sl4Var, xb5Var, yb5Var, context, looper);
        this.F = true;
        this.G = sl4Var;
        this.H = bundle;
        this.I = (Integer) sl4Var.h;
    }

    public final void B(kbf kbfVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? knb.a(this.h).b() : null;
            Integer num = this.I;
            t2h.h(num);
            wdf wdfVar = new wdf(2, account, num.intValue(), b);
            cdf cdfVar = (cdf) k();
            hdf hdfVar = new hdf(1, wdfVar);
            Parcel c = cdfVar.c();
            pcf.b(c, hdfVar);
            pcf.c(c, kbfVar);
            cdfVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                kbfVar.U(new ndf(1, new mx2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof cdf ? (cdf) queryLocalInterface : new cdf(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // aj0
    public final Bundle h() {
        sl4 sl4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) sl4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) sl4Var.a);
        }
        return bundle;
    }

    @Override // aj0
    public final int i() {
        return 12451000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // aj0
    public final boolean w() {
        return this.F;
    }
}
