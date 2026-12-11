// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ij6 extends c4 {
    public static final Parcelable.Creator<ij6> CREATOR = new ktf((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public ij6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        i7f.s(parcel, r);
    }
}
