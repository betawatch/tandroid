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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cwa extends k65 {
    public final boolean F;
    public final eh4 G;
    public final Bundle H;
    public final Integer I;

    public cwa(Context context, Looper looper, eh4 eh4Var, Bundle bundle, q65 q65Var, r65 r65Var) {
        super(44, eh4Var, q65Var, r65Var, context, looper);
        this.F = true;
        this.G = eh4Var;
        this.H = bundle;
        this.I = (Integer) eh4Var.h;
    }

    public final void B(dkd dkdVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? vgb.a(this.h).b() : null;
            Integer num = this.I;
            raf.h(num);
            nmd nmdVar = new nmd(2, account, num.intValue(), b);
            vld vldVar = (vld) k();
            amd amdVar = new amd(1, nmdVar);
            Parcel c = vldVar.c();
            ild.b(c, amdVar);
            ild.c(c, dkdVar);
            vldVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                dkdVar.U(new gmd(1, new kv2(8, null, null), null));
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
        return queryLocalInterface instanceof vld ? (vld) queryLocalInterface : new vld(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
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
