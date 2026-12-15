// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ek6 extends c4 {
    public static final Parcelable.Creator<ek6> CREATOR = new dvf((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public ek6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9f.s(parcel, r);
    }
}
