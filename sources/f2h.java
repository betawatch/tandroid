// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f2h extends c4 {
    public static final Parcelable.Creator<f2h> CREATOR = new wrg((byte) 20);
    public final byte[] a;

    public f2h(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.c(parcel, 2, this.a);
        s4h.s(parcel, r);
    }
}
