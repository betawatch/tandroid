// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class i2f extends c4 {
    public static final Parcelable.Creator<i2f> CREATOR = new jxe((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public i2f(int i, int i2, float f, int i3) {
        if (i != 1) {
            hi6.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(1);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        o9f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        o9f.s(parcel, r);
    }
}
