// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pk6 extends c4 {
    public static final Parcelable.Creator<pk6> CREATOR = new xqe((byte) 10);
    public String a;
    public qk6 b;
    public mvb c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.k(parcel, 5, this.c, i);
        u2f.s(parcel, r);
    }
}
