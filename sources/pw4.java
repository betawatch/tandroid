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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pw4 extends e4 {
    public static final Parcelable.Creator<pw4> CREATOR = new edi((byte) 1);
    public static final Scope[] I = new Scope[0];
    public static final a94[] J = new a94[0];
    public final String H;
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public IBinder e;
    public Scope[] f;
    public Bundle h;
    public Account n;
    public a94[] r;
    public a94[] s;
    public final boolean w;
    public final int x;
    public boolean y;

    public pw4(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, a94[] a94VarArr, a94[] a94VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? I : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        a94[] a94VarArr3 = J;
        a94[] a94VarArr4 = a94VarArr == null ? a94VarArr3 : a94VarArr;
        a94VarArr3 = a94VarArr2 != null ? a94VarArr2 : a94VarArr3;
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
                int i5 = h5.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                hk5 iriVar = queryLocalInterface instanceof hk5 ? (hk5) queryLocalInterface : new iri(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        iri iriVar2 = (iri) iriVar;
                        Parcel P = iriVar2.P(iriVar2.R(), 2);
                        Account account3 = (Account) utg.a(P, Account.CREATOR);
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
        this.r = a94VarArr4;
        this.s = a94VarArr3;
        this.w = z;
        this.x = i4;
        this.y = z2;
        this.H = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        edi.a(this, parcel, i);
    }
}
