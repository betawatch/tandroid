// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gdd extends c4 {
    public static final Parcelable.Creator<gdd> CREATOR = new lbd((byte) 11);
    public final int a;
    public final tdd b;

    public gdd(int i, tdd tddVar) {
        this.a = i;
        this.b = tddVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.k(parcel, 2, this.b, i);
        y3f.s(parcel, r);
    }
}
