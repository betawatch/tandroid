// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class r7f extends c4 {
    public static final Parcelable.Creator<r7f> CREATOR = new jxe((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        int i2 = this.a;
        o9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        o9f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        o9f.s(parcel, r);
    }
}
