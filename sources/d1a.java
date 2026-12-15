// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class d1a extends c4 {
    public static final Parcelable.Creator<d1a> CREATOR = new jxe((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.k(parcel, 3, this.b, i);
        o9f.k(parcel, 4, this.c, i);
        long j = this.d;
        o9f.q(parcel, 5, 8);
        parcel.writeLong(j);
        o9f.c(parcel, 6, this.e);
        o9f.s(parcel, r);
        this.c = null;
    }
}
