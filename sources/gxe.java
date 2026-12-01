// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gxe extends c4 {
    public static final Parcelable.Creator<gxe> CREATOR = new zre((byte) 17);
    public Bundle a;
    public ha4[] b;
    public int c;
    public bu2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.b(parcel, 1, this.a);
        x3f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        x3f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        x3f.k(parcel, 4, this.d, i);
        x3f.s(parcel, r);
    }
}
