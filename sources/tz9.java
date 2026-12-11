// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tz9 extends c4 {
    public static final Parcelable.Creator<tz9> CREATOR = new eve((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.k(parcel, 3, this.b, i);
        i7f.k(parcel, 4, this.c, i);
        long j = this.d;
        i7f.q(parcel, 5, 8);
        parcel.writeLong(j);
        i7f.c(parcel, 6, this.e);
        i7f.s(parcel, r);
        this.c = null;
    }
}
