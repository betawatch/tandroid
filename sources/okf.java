// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class okf extends c4 {
    public static final Parcelable.Creator<okf> CREATOR = new lbf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.m(parcel, 1, this.a);
        w4f.g(parcel, 2, this.b);
        w4f.k(parcel, 3, this.c, i);
        w4f.c(parcel, 4, this.d);
        w4f.s(parcel, r);
    }
}
