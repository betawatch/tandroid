// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cl5 extends c4 {
    public static final Parcelable.Creator<cl5> CREATOR = new oig(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public cl5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.c(parcel, 3, this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.s(parcel, r);
    }
}
