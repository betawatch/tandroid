// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class aif extends c4 {
    public static final Parcelable.Creator<aif> CREATOR = new s7f((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = this.a;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        hkf.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        hkf.s(parcel, r);
    }
}
