// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class al5 extends c4 {
    public static final Parcelable.Creator<al5> CREATOR = new dwd(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public al5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.c(parcel, 3, this.b);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q9f.s(parcel, r);
    }
}
