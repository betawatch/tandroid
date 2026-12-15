// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uid extends c4 {
    public static final Parcelable.Creator<uid> CREATOR = new igd((byte) 15);
    public final int a;
    public final IBinder b;
    public final mv2 c;
    public final boolean d;
    public final boolean e;

    public uid(int i, IBinder iBinder, mv2 mv2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = mv2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object qtfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uid)) {
            return false;
        }
        uid uidVar = (uid) obj;
        if (!this.c.equals(uidVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            qtfVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            qtfVar = queryLocalInterface instanceof dp5 ? (dp5) queryLocalInterface : new qtf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = uidVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof dp5 ? (dp5) queryLocalInterface2 : new qtf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return x5f.a(qtfVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.f(parcel, 2, this.b);
        c9f.k(parcel, 3, this.c, i);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9f.s(parcel, r);
    }
}
