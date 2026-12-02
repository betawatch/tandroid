// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ml6 extends c4 {
    public static final Parcelable.Creator<ml6> CREATOR = new ase((byte) 10);
    public String a;
    public nl6 b;
    public twb c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.k(parcel, 3, this.b, i);
        y3f.k(parcel, 5, this.c, i);
        y3f.s(parcel, r);
    }
}
