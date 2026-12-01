// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class j2f extends c4 {
    public static final Parcelable.Creator<j2f> CREATOR = new ase((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        y3f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        y3f.s(parcel, r);
    }
}
