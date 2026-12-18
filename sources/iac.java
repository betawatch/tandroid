// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iac extends c4 {
    public static final Parcelable.Creator<iac> CREATOR = new s7f(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        long j = this.a;
        hkf.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        hkf.q(parcel, 3, 8);
        parcel.writeLong(j2);
        hkf.s(parcel, r);
    }
}
