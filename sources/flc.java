// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class flc extends c4 {
    public static final Parcelable.Creator<flc> CREATOR = new evd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = this.a;
        hkf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        hkf.l(parcel, 2, this.b);
        hkf.l(parcel, 3, this.c);
        hkf.s(parcel, r);
    }
}
