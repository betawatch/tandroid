// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class p2f extends c4 {
    public static final Parcelable.Creator<p2f> CREATOR = new jxe((byte) 17);
    public Bundle a;
    public yb4[] b;
    public int c;
    public ov2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.b(parcel, 1, this.a);
        o9f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        o9f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        o9f.k(parcel, 4, this.d, i);
        o9f.s(parcel, r);
    }
}
