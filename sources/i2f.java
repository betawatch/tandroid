// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class i2f extends c4 {
    public static final Parcelable.Creator<i2f> CREATOR = new zre((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        int i2 = this.a;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        x3f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        x3f.s(parcel, r);
    }
}
