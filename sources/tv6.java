// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tv6 extends c4 {
    public static final Parcelable.Creator<tv6> CREATOR = new faf((byte) 10);
    public String a;
    public uv6 b;
    public kcc c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.k(parcel, 3, this.b, i);
        umf.k(parcel, 5, this.c, i);
        umf.s(parcel, r);
    }
}
