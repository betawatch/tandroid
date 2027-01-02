// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fmi extends e4 {
    public static final Parcelable.Creator<fmi> CREATOR = new edi((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.m(parcel, 1, this.a);
        c9i.g(parcel, 2, this.b);
        c9i.k(parcel, 3, this.c, i);
        c9i.c(parcel, 4, this.d);
        c9i.s(parcel, r);
    }
}
