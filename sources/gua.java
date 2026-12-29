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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gua extends q75 {
    public final boolean F;
    public final bi4 G;
    public final Bundle H;
    public final Integer I;

    public gua(Context context, Looper looper, bi4 bi4Var, Bundle bundle, x75 x75Var, y75 y75Var) {
        super(44, bi4Var, x75Var, y75Var, context, looper);
        this.F = true;
        this.G = bi4Var;
        this.H = bundle;
        this.I = (Integer) bi4Var.h;
    }

    public final void B(d7g d7gVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? teb.a(this.h).b() : null;
            Integer num = this.I;
            ryh.h(num);
            p9g p9gVar = new p9g(2, account, num.intValue(), b);
            v8g v8gVar = (v8g) k();
            a9g a9gVar = new a9g(1, p9gVar);
            Parcel c = v8gVar.c();
            i8g.b(c, a9gVar);
            i8g.c(c, d7gVar);
            v8gVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                d7gVar.U(new g9g(1, new wu2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof v8g ? (v8g) queryLocalInterface : new v8g(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // hi0
    public final Bundle h() {
        bi4 bi4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) bi4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) bi4Var.a);
        }
        return bundle;
    }

    @Override // hi0
    public final int i() {
        return 12451000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // hi0
    public final boolean w() {
        return this.F;
    }
}
