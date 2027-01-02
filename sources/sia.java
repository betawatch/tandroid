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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sia extends a35 {
    public final boolean F;
    public final ee4 G;
    public final Bundle H;
    public final Integer I;

    public sia(Context context, Looper looper, ee4 ee4Var, Bundle bundle, g35 g35Var, h35 h35Var) {
        super(44, ee4Var, g35Var, h35Var, context, looper);
        this.F = true;
        this.G = ee4Var;
        this.H = bundle;
        this.I = (Integer) ee4Var.h;
    }

    public final void B(peg pegVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? l2b.a(this.h).b() : null;
            Integer num = this.I;
            c7i.h(num);
            zgg zggVar = new zgg(2, account, num.intValue(), b);
            hgg hggVar = (hgg) k();
            mgg mggVar = new mgg(1, zggVar);
            Parcel c = hggVar.c();
            ufg.b(c, mggVar);
            ufg.c(c, pegVar);
            hggVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                pegVar.U(new sgg(1, new ks2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // ai0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof hgg ? (hgg) queryLocalInterface : new hgg(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // ai0
    public final Bundle h() {
        ee4 ee4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) ee4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) ee4Var.a);
        }
        return bundle;
    }

    @Override // ai0
    public final int i() {
        return 12451000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // ai0
    public final boolean w() {
        return this.F;
    }
}
