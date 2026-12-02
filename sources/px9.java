// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class px9 extends c4 {
    public static final Parcelable.Creator<px9> CREATOR = new zse((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.k(parcel, 3, this.b, i);
        w4f.k(parcel, 4, this.c, i);
        long j = this.d;
        w4f.q(parcel, 5, 8);
        parcel.writeLong(j);
        w4f.c(parcel, 6, this.e);
        w4f.s(parcel, r);
        this.c = null;
    }
}
