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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class c55 extends c4 {
    public static final Parcelable.Creator<c55> CREATOR = new grf((byte) 1);
    public static final Scope[] I = new Scope[0];
    public static final ng4[] J = new ng4[0];
    public final String H;
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public IBinder e;
    public Scope[] f;
    public Bundle h;
    public Account n;
    public ng4[] r;
    public ng4[] s;
    public final boolean w;
    public final int x;
    public boolean y;

    public c55(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, ng4[] ng4VarArr, ng4[] ng4VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? I : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        ng4[] ng4VarArr3 = J;
        ng4[] ng4VarArr4 = ng4VarArr == null ? ng4VarArr3 : ng4VarArr;
        ng4VarArr3 = ng4VarArr2 != null ? ng4VarArr2 : ng4VarArr3;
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
                dv5 n5gVar = queryLocalInterface instanceof dv5 ? (dv5) queryLocalInterface : new n5g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        n5g n5gVar2 = (n5g) n5gVar;
                        Parcel P = n5gVar2.P(n5gVar2.R(), 2);
                        Account account3 = (Account) u7e.a(P, Account.CREATOR);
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
        this.r = ng4VarArr4;
        this.s = ng4VarArr3;
        this.w = z;
        this.x = i4;
        this.y = z2;
        this.H = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        grf.a(this, parcel, i);
    }
}
