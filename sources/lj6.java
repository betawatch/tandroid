// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lj6 extends c4 {
    public static final Parcelable.Creator<lj6> CREATOR = new fpe((byte) 10);
    public String a;
    public mj6 b;
    public fub c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.k(parcel, 5, this.c, i);
        a1f.s(parcel, r);
    }
}
