// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u5i extends c4 {
    public static final Parcelable.Creator<u5i> CREATOR = new w5i((byte) 4);
    public final byte[] a;

    public u5i(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.c(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
