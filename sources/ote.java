// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ote extends c4 {
    public static final Parcelable.Creator<ote> CREATOR = new jee((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public ote(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        o9f.p(parcel, 4, this.c);
        o9f.s(parcel, r);
    }
}
