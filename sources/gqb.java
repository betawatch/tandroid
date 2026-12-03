// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gqb extends c4 {
    public static final Parcelable.Creator<gqb> CREATOR = new jcd((byte) 0);
    public final int a;
    public List b;

    public gqb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.p(parcel, 2, this.b);
        v4f.s(parcel, r);
    }
}
