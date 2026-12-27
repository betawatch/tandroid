// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jjh extends c4 {
    public static final Parcelable.Creator<jjh> CREATOR = new gah((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.m(parcel, 1, this.a);
        s4h.g(parcel, 2, this.b);
        s4h.k(parcel, 3, this.c, i);
        s4h.c(parcel, 4, this.d);
        s4h.s(parcel, r);
    }
}
