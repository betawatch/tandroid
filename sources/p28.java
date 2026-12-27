// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p28 extends c4 {
    public static final Parcelable.Creator<p28> CREATOR = new qrh((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public p28(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        g6h.l(parcel, 4, this.c);
        g6h.s(parcel, r);
    }
}
