// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ahd extends c4 {
    public static final Parcelable.Creator<ahd> CREATOR = new qed((byte) 15);
    public final int a;
    public final IBinder b;
    public final av2 c;
    public final boolean d;
    public final boolean e;

    public ahd(int i, IBinder iBinder, av2 av2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = av2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object xrfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ahd)) {
            return false;
        }
        ahd ahdVar = (ahd) obj;
        if (!this.c.equals(ahdVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            xrfVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            xrfVar = queryLocalInterface instanceof io5 ? (io5) queryLocalInterface : new xrf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = ahdVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof io5 ? (io5) queryLocalInterface2 : new xrf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return d4f.a(xrfVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.f(parcel, 2, this.b);
        i7f.k(parcel, 3, this.c, i);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        i7f.s(parcel, r);
    }
}
