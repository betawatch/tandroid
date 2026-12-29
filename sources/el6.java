// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class el6 extends c4 {
    public static final Parcelable.Creator<el6> CREATOR = new rli((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public el6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        n0i.s(parcel, r);
    }
}
