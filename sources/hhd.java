// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hhd extends c4 {
    public static final Parcelable.Creator<hhd> CREATOR = new vgd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public hhd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.l(parcel, 2, this.b);
        q9f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q9f.s(parcel, r);
    }
}
