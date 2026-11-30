// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qxd extends c4 {
    public static final Parcelable.Creator<qxd> CREATOR = new exd((byte) 1);
    public final int a;
    public final int b;

    public qxd(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        a1f.s(parcel, r);
    }
}
