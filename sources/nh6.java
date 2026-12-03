// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nh6 extends c4 {
    public static final Parcelable.Creator<nh6> CREATOR = new erf((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public nh6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        v4f.s(parcel, r);
    }
}
