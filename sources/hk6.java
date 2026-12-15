// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hk6 extends c4 {
    public static final Parcelable.Creator<hk6> CREATOR = new pvf((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public hk6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o9f.s(parcel, r);
    }
}
