// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a2e extends c4 {
    public static final Parcelable.Creator<a2e> CREATOR = new xyd((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public a2e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u2f.s(parcel, r);
    }
}
