// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fhf extends c4 {
    public static final Parcelable.Creator<fhf> CREATOR = new c8f((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.m(parcel, 1, this.a);
        m1f.g(parcel, 2, this.b);
        m1f.k(parcel, 3, this.c, i);
        m1f.c(parcel, 4, this.d);
        m1f.s(parcel, r);
    }
}
