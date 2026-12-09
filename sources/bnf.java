// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bnf extends c4 {
    public static final Parcelable.Creator<bnf> CREATOR = new ydf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.m(parcel, 1, this.a);
        r7f.g(parcel, 2, this.b);
        r7f.k(parcel, 3, this.c, i);
        r7f.c(parcel, 4, this.d);
        r7f.s(parcel, r);
    }
}
