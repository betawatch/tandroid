// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hk7 extends c4 {
    public static final Parcelable.Creator<hk7> CREATOR = new q07((byte) 29);
    public final boolean a;
    public final int b;

    public hk7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.s(parcel, r);
    }
}
