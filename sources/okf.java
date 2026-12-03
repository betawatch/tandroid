// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
