// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qq5 extends c4 {
    public static final Parcelable.Creator<qq5> CREATOR = new gsf(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public qq5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.c(parcel, 3, this.b);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        g6h.s(parcel, r);
    }
}
