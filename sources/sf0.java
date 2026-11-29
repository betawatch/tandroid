// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sf0 extends c4 {
    public static final Parcelable.Creator<sf0> CREATOR = new q6e((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = this.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        m1f.l(parcel, 5, this.d);
        m1f.s(parcel, r);
    }
}
