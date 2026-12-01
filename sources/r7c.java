// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class r7c extends c4 {
    public static final Parcelable.Creator<r7c> CREATOR = new ffd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        y3f.l(parcel, 2, this.b);
        y3f.l(parcel, 3, this.c);
        y3f.s(parcel, r);
    }
}
