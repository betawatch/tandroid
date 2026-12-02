// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tyc extends c4 {
    public static final Parcelable.Creator<tyc> CREATOR = new laf((byte) 9);
    public String a;
    public String b;
    public twb c;
    public wfc d;
    public wfc e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.k(parcel, 4, this.c, i);
        y3f.k(parcel, 5, this.d, i);
        y3f.k(parcel, 6, this.e, i);
        y3f.s(parcel, r);
    }
}
