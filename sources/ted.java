// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ted extends c4 {
    public static final Parcelable.Creator<ted> CREATOR = new jcd((byte) 15);
    public final int a;
    public final IBinder b;
    public final su2 c;
    public final boolean d;
    public final boolean e;

    public ted(int i, IBinder iBinder, su2 su2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = su2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object rpfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ted)) {
            return false;
        }
        ted tedVar = (ted) obj;
        if (!this.c.equals(tedVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            rpfVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            rpfVar = queryLocalInterface instanceof sm5 ? (sm5) queryLocalInterface : new rpf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = tedVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof sm5 ? (sm5) queryLocalInterface2 : new rpf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return p1f.a(rpfVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.f(parcel, 2, this.b);
        v4f.k(parcel, 3, this.c, i);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        v4f.s(parcel, r);
    }
}
