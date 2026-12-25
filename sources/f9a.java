// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f9a extends c4 {
    public static final Parcelable.Creator<f9a> CREATOR = new w8f((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.k(parcel, 3, this.b, i);
        nlf.k(parcel, 4, this.c, i);
        long j = this.d;
        nlf.q(parcel, 5, 8);
        parcel.writeLong(j);
        nlf.c(parcel, 6, this.e);
        nlf.s(parcel, r);
        this.c = null;
    }
}
