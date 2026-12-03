// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mxb extends c4 {
    public static final Parcelable.Creator<mxb> CREATOR = new zse(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        long j = this.a;
        w4f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        w4f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        w4f.s(parcel, r);
    }
}
