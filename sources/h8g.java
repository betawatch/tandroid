// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h8g extends c4 {
    public static final Parcelable.Creator<h8g> CREATOR = new j8g((byte) 0);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public h8g(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        umf.s(parcel, r);
    }
}
