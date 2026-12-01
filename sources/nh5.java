// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class nh5 extends c4 {
    public static final Parcelable.Creator<nh5> CREATOR = new sqd(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public nh5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.c(parcel, 3, this.b);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        y3f.s(parcel, r);
    }
}
