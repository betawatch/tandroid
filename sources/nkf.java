// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nkf extends c4 {
    public static final Parcelable.Creator<nkf> CREATOR = new faf((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        umf.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        umf.s(parcel, r);
    }
}
