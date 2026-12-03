// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class okf extends c4 {
    public static final Parcelable.Creator<okf> CREATOR = new kbf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final gxe c;

    public okf(int i, ArrayList arrayList, gxe gxeVar) {
        this.a = i;
        this.b = arrayList;
        this.c = gxeVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.p(parcel, 2, this.b);
        v4f.k(parcel, 3, this.c, i);
        v4f.s(parcel, r);
    }
}
