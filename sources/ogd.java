// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ogd extends c4 {
    public static final Parcelable.Creator<ogd> CREATOR = new eed((byte) 15);
    public final int a;
    public final IBinder b;
    public final wu2 c;
    public final boolean d;
    public final boolean e;

    public ogd(int i, IBinder iBinder, wu2 wu2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = wu2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object mrfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ogd)) {
            return false;
        }
        ogd ogdVar = (ogd) obj;
        if (!this.c.equals(ogdVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            mrfVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            mrfVar = queryLocalInterface instanceof fn5 ? (fn5) queryLocalInterface : new mrf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = ogdVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof fn5 ? (fn5) queryLocalInterface2 : new mrf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return o3f.a(mrfVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.f(parcel, 2, this.b);
        u6f.k(parcel, 3, this.c, i);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u6f.s(parcel, r);
    }
}
