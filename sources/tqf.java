// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tqf extends c4 {
    public static final Parcelable.Creator<tqf> CREATOR = new d2i((byte) 9);
    public String a;
    public String b;
    public qme c;
    public v5f d;
    public v5f e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.k(parcel, 4, this.c, i);
        wwh.k(parcel, 5, this.d, i);
        wwh.k(parcel, 6, this.e, i);
        wwh.s(parcel, r);
    }
}
