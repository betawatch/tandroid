// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lue extends c4 {
    public static final Parcelable.Creator<lue> CREATOR = new fpe((byte) 17);
    public Bundle a;
    public j94[] b;
    public int c;
    public ht2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.b(parcel, 1, this.a);
        a1f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        a1f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        a1f.k(parcel, 4, this.d, i);
        a1f.s(parcel, r);
    }
}
