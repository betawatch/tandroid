// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eke extends c4 {
    public static final Parcelable.Creator<eke> CREATOR = new z8e((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public eke(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        x3f.s(parcel, r);
    }
}
