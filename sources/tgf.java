// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tgf extends c4 {
    public static final Parcelable.Creator<tgf> CREATOR = new q7f((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.m(parcel, 1, this.a);
        a1f.g(parcel, 2, this.b);
        a1f.k(parcel, 3, this.c, i);
        a1f.c(parcel, 4, this.d);
        a1f.s(parcel, r);
    }
}
