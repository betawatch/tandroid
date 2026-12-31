// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class idi extends e4 {
    public static final Parcelable.Creator<idi> CREATOR = new kdi((byte) 4);
    public final byte[] a;

    public idi(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.c(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
