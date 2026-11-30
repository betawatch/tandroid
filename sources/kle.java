// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kle extends c4 {
    public static final Parcelable.Creator<kle> CREATOR = new d6e((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public kle(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        a1f.p(parcel, 4, this.c);
        a1f.s(parcel, r);
    }
}
