// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a4d extends c4 {
    public static final Parcelable.Creator<a4d> CREATOR = new uff((byte) 9);
    public String a;
    public String b;
    public y1c c;
    public ykc d;
    public ykc e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.k(parcel, 4, this.c, i);
        o9f.k(parcel, 5, this.d, i);
        o9f.k(parcel, 6, this.e, i);
        o9f.s(parcel, r);
    }
}
