// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nkf extends c4 {
    public static final Parcelable.Creator<nkf> CREATOR = new kbf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.m(parcel, 1, this.a);
        v4f.g(parcel, 2, this.b);
        v4f.k(parcel, 3, this.c, i);
        v4f.c(parcel, 4, this.d);
        v4f.s(parcel, r);
    }
}
