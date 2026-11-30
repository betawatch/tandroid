// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lif extends c4 {
    public static final Parcelable.Creator<lif> CREATOR = new i9f((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.m(parcel, 1, this.a);
        u2f.g(parcel, 2, this.b);
        u2f.k(parcel, 3, this.c, i);
        u2f.c(parcel, 4, this.d);
        u2f.s(parcel, r);
    }
}
