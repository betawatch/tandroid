// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hbi extends c4 {
    public static final Parcelable.Creator<hbi> CREATOR = new d2i((byte) 18);
    public final int a;
    public final ArrayList b;
    public final aoh c;

    public hbi(int i, ArrayList arrayList, aoh aohVar) {
        this.a = i;
        this.b = arrayList;
        this.c = aohVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.p(parcel, 2, this.b);
        wwh.k(parcel, 3, this.c, i);
        wwh.s(parcel, r);
    }
}
