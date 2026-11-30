// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class d4e extends c4 {
    public static final Parcelable.Creator<d4e> CREATOR = new exd((byte) 27);
    public final int a;
    public final nge b;

    public d4e(int i, nge ngeVar) {
        this.a = i;
        this.b = ngeVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.s(parcel, r);
    }
}
