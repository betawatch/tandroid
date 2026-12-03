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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nqa extends m35 {
    public final boolean F;
    public final yf4 G;
    public final Bundle H;
    public final Integer I;

    public nqa(Context context, Looper looper, yf4 yf4Var, Bundle bundle, t35 t35Var, u35 u35Var) {
        super(44, yf4Var, t35Var, u35Var, context, looper);
        this.F = true;
        this.G = yf4Var;
        this.H = bundle;
        this.I = (Integer) yf4Var.h;
    }

    public final void B(hcd hcdVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? uab.a(this.h).b() : null;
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
                hcdVar.U(new ked(1, new ru2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof zdd ? (zdd) queryLocalInterface : new zdd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // fh0
    public final Bundle h() {
        yf4 yf4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) yf4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) yf4Var.a);
        }
        return bundle;
    }

    @Override // fh0
    public final int i() {
        return 12451000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // fh0
    public final boolean w() {
        return this.F;
    }
}
