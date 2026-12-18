// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class utd extends c4 {
    public static final Parcelable.Creator<utd> CREATOR = new ird((byte) 15);
    public final int a;
    public final IBinder b;
    public final sw2 c;
    public final boolean d;
    public final boolean e;

    public utd(int i, IBinder iBinder, sw2 sw2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = sw2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object k4gVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof utd)) {
            return false;
        }
        utd utdVar = (utd) obj;
        if (!this.c.equals(utdVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            k4gVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            k4gVar = queryLocalInterface instanceof au5 ? (au5) queryLocalInterface : new k4g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = utdVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof au5 ? (au5) queryLocalInterface2 : new k4g(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return ghf.a(k4gVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.f(parcel, 2, this.b);
        hkf.k(parcel, 3, this.c, i);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        hkf.s(parcel, r);
    }
}
