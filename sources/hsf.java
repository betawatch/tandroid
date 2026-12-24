// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class hsf extends c4 {
    public static final Parcelable.Creator<hsf> CREATOR = new ejf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.m(parcel, 1, this.a);
        ucf.g(parcel, 2, this.b);
        ucf.k(parcel, 3, this.c, i);
        ucf.c(parcel, 4, this.d);
        ucf.s(parcel, r);
    }
}
