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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jua extends z55 {
    public final boolean F;
    public final hh4 G;
    public final Bundle H;
    public final Integer I;

    public jua(Context context, Looper looper, hh4 hh4Var, Bundle bundle, g65 g65Var, h65 h65Var) {
        super(44, hh4Var, g65Var, h65Var, context, looper);
        this.F = true;
        this.G = hh4Var;
        this.H = bundle;
        this.I = (Integer) hh4Var.h;
    }

    public final void B(rgd rgdVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? zeb.a(this.h).b() : null;
            Integer num = this.I;
            l7f.h(num);
            djd djdVar = new djd(2, account, num.intValue(), b);
            jid jidVar = (jid) k();
            oid oidVar = new oid(1, djdVar);
            Parcel c = jidVar.c();
            whd.b(c, oidVar);
            whd.c(c, rgdVar);
            jidVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                rgdVar.U(new uid(1, new mv2(8, null, null), null));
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
        return queryLocalInterface instanceof jid ? (jid) queryLocalInterface : new jid(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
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
