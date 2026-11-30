// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gj7 extends c4 {
    public static final Parcelable.Creator<gj7> CREATOR = new rz6((byte) 29);
    public final boolean a;
    public final int b;

    public gj7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.s(parcel, r);
    }
}
