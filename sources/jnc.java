// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jnc extends c4 {
    public static final Parcelable.Creator<jnc> CREATOR = new sxd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        umf.l(parcel, 2, this.b);
        umf.l(parcel, 3, this.c);
        umf.s(parcel, r);
    }
}
