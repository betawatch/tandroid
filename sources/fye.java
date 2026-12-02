// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fye extends c4 {
    public static final Parcelable.Creator<fye> CREATOR = new zse((byte) 17);
    public Bundle a;
    public bb4[] b;
    public int c;
    public tu2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.b(parcel, 1, this.a);
        w4f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        w4f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        w4f.k(parcel, 4, this.d, i);
        w4f.s(parcel, r);
    }
}
