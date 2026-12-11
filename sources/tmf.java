// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tmf extends c4 {
    public static final Parcelable.Creator<tmf> CREATOR = new qdf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.m(parcel, 1, this.a);
        i7f.g(parcel, 2, this.b);
        i7f.k(parcel, 3, this.c, i);
        i7f.c(parcel, 4, this.d);
        i7f.s(parcel, r);
    }
}
