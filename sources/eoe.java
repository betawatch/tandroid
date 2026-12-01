// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eoe extends c4 {
    public static final Parcelable.Creator<eoe> CREATOR = new z8e((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public eoe(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        x3f.p(parcel, 4, this.c);
        x3f.s(parcel, r);
    }
}
