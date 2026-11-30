// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sie extends c4 {
    public static final Parcelable.Creator<sie> CREATOR = new w7e((byte) 14);
    public final int a;
    public final und b;

    public sie(int i, und undVar) {
        this.a = i;
        this.b = undVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.s(parcel, r);
    }
}
