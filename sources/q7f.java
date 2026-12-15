// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class q7f extends c4 {
    public static final Parcelable.Creator<q7f> CREATOR = new hxe((byte) 20);
    public final byte[] a;

    public q7f(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.c(parcel, 2, this.a);
        m9f.s(parcel, r);
    }
}
