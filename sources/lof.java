// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lof extends c4 {
    public static final Parcelable.Creator<lof> CREATOR = new iff((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.m(parcel, 1, this.a);
        c9f.g(parcel, 2, this.b);
        c9f.k(parcel, 3, this.c, i);
        c9f.c(parcel, 4, this.d);
        c9f.s(parcel, r);
    }
}
