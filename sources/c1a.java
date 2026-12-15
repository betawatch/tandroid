// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class c1a extends c4 {
    public static final Parcelable.Creator<c1a> CREATOR = new hxe((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.k(parcel, 3, this.b, i);
        m9f.k(parcel, 4, this.c, i);
        long j = this.d;
        m9f.q(parcel, 5, 8);
        parcel.writeLong(j);
        m9f.c(parcel, 6, this.e);
        m9f.s(parcel, r);
        this.c = null;
    }
}
