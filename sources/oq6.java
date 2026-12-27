// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oq6 extends c4 {
    public static final Parcelable.Creator<oq6> CREATOR = new bqh((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public oq6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4h.s(parcel, r);
    }
}
