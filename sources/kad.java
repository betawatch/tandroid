// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kad extends c4 {
    public static final Parcelable.Creator<kad> CREATOR = new q07((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public kad(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.l(parcel, 2, this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
