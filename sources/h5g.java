// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h5g extends c4 {
    public static final Parcelable.Creator<h5g> CREATOR = new j8g((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static h5g b(b73 b73Var) {
        h5g h5gVar = new h5g();
        lf0 lf0Var = (lf0) b73Var.b;
        h5gVar.a = lf0Var.a;
        h5gVar.b = lf0Var.b;
        h5gVar.e = lf0Var.c;
        h5gVar.c = 0;
        h5gVar.d = 0L;
        return h5gVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        umf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        umf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        umf.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        umf.q(parcel, 6, 4);
        parcel.writeInt(i5);
        umf.s(parcel, r);
    }
}
