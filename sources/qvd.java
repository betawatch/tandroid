// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qvd extends c4 {
    public static final Parcelable.Creator<qvd> CREATOR = new vtd((byte) 11);
    public final int a;
    public final fwd b;

    public qvd(int i, fwd fwdVar) {
        this.a = i;
        this.b = fwdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 2, this.b, i);
        umf.s(parcel, r);
    }
}
