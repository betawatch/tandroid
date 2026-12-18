// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fzf extends c4 {
    public static final Parcelable.Creator<fzf> CREATOR = new cqf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.m(parcel, 1, this.a);
        hkf.g(parcel, 2, this.b);
        hkf.k(parcel, 3, this.c, i);
        hkf.c(parcel, 4, this.d);
        hkf.s(parcel, r);
    }
}
