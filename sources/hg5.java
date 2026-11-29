// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hg5 extends c4 {
    public static final Parcelable.Creator<hg5> CREATOR = new iod(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public hg5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.c(parcel, 3, this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m1f.s(parcel, r);
    }
}
