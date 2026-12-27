// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ndf extends c4 {
    public static final Parcelable.Creator<ndf> CREATOR = new mbf((byte) 12);
    public final int a;
    public final mx2 b;
    public final ydf c;

    public ndf(int i, mx2 mx2Var, ydf ydfVar) {
        this.a = i;
        this.b = mx2Var;
        this.c = ydfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.k(parcel, 2, this.b, i);
        s4h.k(parcel, 3, this.c, i);
        s4h.s(parcel, r);
    }
}
