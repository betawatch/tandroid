// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ked extends c4 {
    public static final Parcelable.Creator<ked> CREATOR = new jcd((byte) 12);
    public final int a;
    public final su2 b;
    public final ted c;

    public ked(int i, su2 su2Var, ted tedVar) {
        this.a = i;
        this.b = su2Var;
        this.c = tedVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.k(parcel, 2, this.b, i);
        v4f.k(parcel, 3, this.c, i);
        v4f.s(parcel, r);
    }
}
