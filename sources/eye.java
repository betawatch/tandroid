// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class eye extends c4 {
    public static final Parcelable.Creator<eye> CREATOR = new yse((byte) 17);
    public Bundle a;
    public ab4[] b;
    public int c;
    public tu2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.b(parcel, 1, this.a);
        v4f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        v4f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        v4f.k(parcel, 4, this.d, i);
        v4f.s(parcel, r);
    }
}
