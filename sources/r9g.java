// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class r9g extends c4 {
    public static final Parcelable.Creator<r9g> CREATOR = new f7g((byte) 15);
    public final int a;
    public final IBinder b;
    public final wu2 c;
    public final boolean d;
    public final boolean e;

    public r9g(int i, IBinder iBinder, wu2 wu2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = wu2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object ekiVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r9g)) {
            return false;
        }
        r9g r9gVar = (r9g) obj;
        if (!this.c.equals(r9gVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            ekiVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            ekiVar = queryLocalInterface instanceof lp5 ? (lp5) queryLocalInterface : new eki(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = r9gVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof lp5 ? (lp5) queryLocalInterface2 : new eki(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return kxh.a(ekiVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.f(parcel, 2, this.b);
        n0i.k(parcel, 3, this.c, i);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        n0i.s(parcel, r);
    }
}
