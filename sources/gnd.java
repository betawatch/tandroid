// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gnd extends c4 {
    public static final Parcelable.Creator<gnd> CREATOR = new okd(20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public gnd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o9f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        o9f.s(parcel, r);
    }
}
