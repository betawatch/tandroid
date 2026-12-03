// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
