// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ixe extends c4 {
    public static final Parcelable.Creator<ixe> CREATOR = new jxe((byte) 6);
    public final byte[] a;

    public ixe(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.c(parcel, 2, this.a);
        o9f.s(parcel, r);
    }
}
