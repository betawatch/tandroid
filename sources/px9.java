// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class px9 extends c4 {
    public static final Parcelable.Creator<px9> CREATOR = new yse((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.k(parcel, 3, this.b, i);
        v4f.k(parcel, 4, this.c, i);
        long j = this.d;
        v4f.q(parcel, 5, 8);
        parcel.writeLong(j);
        v4f.c(parcel, 6, this.e);
        v4f.s(parcel, r);
        this.c = null;
    }
}
