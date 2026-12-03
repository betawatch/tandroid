// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ibf extends c4 {
    public static final Parcelable.Creator<ibf> CREATOR = new kbf((byte) 4);
    public final byte[] a;

    public ibf(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.c(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
