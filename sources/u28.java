// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u28 extends c4 {
    public static final Parcelable.Creator<u28> CREATOR = new j8g((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public u28(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        umf.l(parcel, 4, this.c);
        umf.s(parcel, r);
    }
}
