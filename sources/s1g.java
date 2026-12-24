// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s1g extends c4 {
    public static final Parcelable.Creator<s1g> CREATOR = new psf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.m(parcel, 1, this.a);
        umf.g(parcel, 2, this.b);
        umf.k(parcel, 3, this.c, i);
        umf.c(parcel, 4, this.d);
        umf.s(parcel, r);
    }
}
