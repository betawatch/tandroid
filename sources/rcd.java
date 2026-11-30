// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rcd extends c4 {
    public static final Parcelable.Creator<rcd> CREATOR = new had((byte) 15);
    public final int a;
    public final IBinder b;
    public final gt2 c;
    public final boolean d;
    public final boolean e;

    public rcd(int i, IBinder iBinder, gt2 gt2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = gt2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object pnfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rcd)) {
            return false;
        }
        rcd rcdVar = (rcd) obj;
        if (!this.c.equals(rcdVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            pnfVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            pnfVar = queryLocalInterface instanceof zk5 ? (zk5) queryLocalInterface : new pnf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = rcdVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof zk5 ? (zk5) queryLocalInterface2 : new pnf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return nze.a(pnfVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.f(parcel, 2, this.b);
        u2f.k(parcel, 3, this.c, i);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u2f.s(parcel, r);
    }
}
