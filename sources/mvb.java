// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mvb extends c4 {
    public static final Parcelable.Creator<mvb> CREATOR = new xqe(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        long j = this.a;
        u2f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        u2f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        u2f.s(parcel, r);
    }
}
