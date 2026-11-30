// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class g1f extends c4 {
    public static final Parcelable.Creator<g1f> CREATOR = new xqe((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = this.a;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        u2f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        u2f.s(parcel, r);
    }
}
