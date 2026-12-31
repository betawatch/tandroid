// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dw9 extends e4 {
    public static final Parcelable.Creator<dw9> CREATOR = new avh((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.k(parcel, 3, this.b, i);
        o8i.k(parcel, 4, this.c, i);
        long j = this.d;
        o8i.q(parcel, 5, 8);
        parcel.writeLong(j);
        o8i.c(parcel, 6, this.e);
        o8i.s(parcel, r);
        this.c = null;
    }
}
