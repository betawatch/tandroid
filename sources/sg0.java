// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sg0 extends c4 {
    public static final Parcelable.Creator<sg0> CREATOR = new s7f((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        int i2 = this.c;
        hkf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        hkf.s(parcel, r);
    }
}
