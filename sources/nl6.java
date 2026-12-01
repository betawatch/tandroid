// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nl6 extends c4 {
    public static final Parcelable.Creator<nl6> CREATOR = new zre((byte) 10);
    public String a;
    public ol6 b;
    public rwb c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.k(parcel, 3, this.b, i);
        x3f.k(parcel, 5, this.c, i);
        x3f.s(parcel, r);
    }
}
