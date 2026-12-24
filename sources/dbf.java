// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dbf extends c4 {
    public static final Parcelable.Creator<dbf> CREATOR = new t0f((byte) 20);
    public final byte[] a;

    public dbf(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.c(parcel, 2, this.a);
        vcf.s(parcel, r);
    }
}
