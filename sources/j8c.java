// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class j8c extends c4 {
    public static final Parcelable.Creator<j8c> CREATOR = new dgd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = this.a;
        v4f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        v4f.l(parcel, 2, this.b);
        v4f.l(parcel, 3, this.c);
        v4f.s(parcel, r);
    }
}
