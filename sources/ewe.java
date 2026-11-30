// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ewe extends c4 {
    public static final Parcelable.Creator<ewe> CREATOR = new xqe((byte) 17);
    public Bundle a;
    public l94[] b;
    public int c;
    public it2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.b(parcel, 1, this.a);
        u2f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        u2f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        u2f.k(parcel, 4, this.d, i);
        u2f.s(parcel, r);
    }
}
