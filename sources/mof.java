// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mof extends c4 {
    public static final Parcelable.Creator<mof> CREATOR = new iff((byte) 18);
    public final int a;
    public final ArrayList b;
    public final f1f c;

    public mof(int i, ArrayList arrayList, f1f f1fVar) {
        this.a = i;
        this.b = arrayList;
        this.c = f1fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.p(parcel, 2, this.b);
        c9f.k(parcel, 3, this.c, i);
        c9f.s(parcel, r);
    }
}
