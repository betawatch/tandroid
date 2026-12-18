// default package

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a45 extends c4 {
    public static final Parcelable.Creator<a45> CREATOR = new cqf((byte) 1);
    public static final Scope[] I = new Scope[0];
    public static final lf4[] J = new lf4[0];
    public final String H;
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public IBinder e;
    public Scope[] f;
    public Bundle h;
    public Account n;
    public lf4[] r;
    public lf4[] s;
    public final boolean w;
    public final int x;
    public boolean y;

    public a45(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, lf4[] lf4VarArr, lf4[] lf4VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? I : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        lf4[] lf4VarArr3 = J;
        lf4[] lf4VarArr4 = lf4VarArr == null ? lf4VarArr3 : lf4VarArr;
        lf4VarArr3 = lf4VarArr2 != null ? lf4VarArr2 : lf4VarArr3;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.d = "com.google.android.gms";
        } else {
            this.d = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = f5.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                au5 k4gVar = queryLocalInterface instanceof au5 ? (au5) queryLocalInterface : new k4g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        k4g k4gVar2 = (k4g) k4gVar;
                        Parcel P = k4gVar2.P(k4gVar2.R(), 2);
                        Account account3 = (Account) o6e.a(P, Account.CREATOR);
                        P.recycle();
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.e = iBinder;
            account2 = account;
        }
        this.n = account2;
        this.f = scopeArr2;
        this.h = bundle2;
        this.r = lf4VarArr4;
        this.s = lf4VarArr3;
        this.w = z;
        this.x = i4;
        this.y = z2;
        this.H = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        cqf.a(this, parcel, i);
    }
}
