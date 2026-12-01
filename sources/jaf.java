// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class jaf extends c4 {
    public static final Parcelable.Creator<jaf> CREATOR = new laf((byte) 4);
    public final byte[] a;

    public jaf(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.c(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
