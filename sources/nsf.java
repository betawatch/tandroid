// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nsf extends c4 {
    public static final Parcelable.Creator<nsf> CREATOR = new psf((byte) 4);
    public final byte[] a;

    public nsf(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.c(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
