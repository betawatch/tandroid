// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dg0 extends c4 {
    public static final Parcelable.Creator<dg0> CREATOR = new jxe((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.l(parcel, 4, this.c);
        o9f.l(parcel, 5, this.d);
        o9f.l(parcel, 6, this.e);
        o9f.l(parcel, 7, this.f);
        o9f.l(parcel, 8, this.h);
        o9f.s(parcel, r);
    }
}
