// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c0a extends c4 {
    public static final Parcelable.Creator<c0a> CREATOR = new mve((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.k(parcel, 3, this.b, i);
        r7f.k(parcel, 4, this.c, i);
        long j = this.d;
        r7f.q(parcel, 5, 8);
        parcel.writeLong(j);
        r7f.c(parcel, 6, this.e);
        r7f.s(parcel, r);
        this.c = null;
    }
}
