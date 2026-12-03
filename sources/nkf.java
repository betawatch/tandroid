// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
