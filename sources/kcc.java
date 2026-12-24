// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kcc extends c4 {
    public static final Parcelable.Creator<kcc> CREATOR = new faf(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        long j = this.a;
        umf.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        umf.q(parcel, 3, 8);
        parcel.writeLong(j2);
        umf.s(parcel, r);
    }
}
