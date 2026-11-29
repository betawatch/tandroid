// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class b8d extends c4 {
    public static final Parcelable.Creator<b8d> CREATOR = new jz6((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public b8d(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.l(parcel, 2, this.b);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m1f.s(parcel, r);
    }
}
