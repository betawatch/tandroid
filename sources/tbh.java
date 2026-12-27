// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tbh extends c4 {
    public static final Parcelable.Creator<tbh> CREATOR = new vbh((byte) 4);
    public final byte[] a;

    public tbh(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.c(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
