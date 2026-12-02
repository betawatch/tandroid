// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hxe extends c4 {
    public static final Parcelable.Creator<hxe> CREATOR = new ase((byte) 17);
    public Bundle a;
    public ga4[] b;
    public int c;
    public bu2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.b(parcel, 1, this.a);
        y3f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        y3f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        y3f.k(parcel, 4, this.d, i);
        y3f.s(parcel, r);
    }
}
