// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ojf extends c4 {
    public static final Parcelable.Creator<ojf> CREATOR = new laf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.m(parcel, 1, this.a);
        y3f.g(parcel, 2, this.b);
        y3f.k(parcel, 3, this.c, i);
        y3f.c(parcel, 4, this.d);
        y3f.s(parcel, r);
    }
}
