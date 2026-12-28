// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i0a extends c4 {
    public static final Parcelable.Creator<i0a> CREATOR = new sjh((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.k(parcel, 3, this.b, i);
        wwh.k(parcel, 4, this.c, i);
        long j = this.d;
        wwh.q(parcel, 5, 8);
        parcel.writeLong(j);
        wwh.c(parcel, 6, this.e);
        wwh.s(parcel, r);
        this.c = null;
    }
}
