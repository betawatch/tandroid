// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mif extends c4 {
    public static final Parcelable.Creator<mif> CREATOR = new i9f((byte) 18);
    public final int a;
    public final ArrayList b;
    public final gve c;

    public mif(int i, ArrayList arrayList, gve gveVar) {
        this.a = i;
        this.b = arrayList;
        this.c = gveVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.p(parcel, 2, this.b);
        u2f.k(parcel, 3, this.c, i);
        u2f.s(parcel, r);
    }
}
