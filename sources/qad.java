// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qad extends c4 {
    public static final Parcelable.Creator<qad> CREATOR = new p8d((byte) 12);
    public final int a;
    public final ft2 b;
    public final zad c;

    public qad(int i, ft2 ft2Var, zad zadVar) {
        this.a = i;
        this.b = ft2Var;
        this.c = zadVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 2, this.b, i);
        a1f.k(parcel, 3, this.c, i);
        a1f.s(parcel, r);
    }
}
