// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cne extends c4 {
    public static final Parcelable.Creator<cne> CREATOR = new w7e((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public cne(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        u2f.p(parcel, 4, this.c);
        u2f.s(parcel, r);
    }
}
