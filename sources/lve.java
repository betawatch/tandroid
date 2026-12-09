// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lve extends c4 {
    public static final Parcelable.Creator<lve> CREATOR = new mve((byte) 6);
    public final byte[] a;

    public lve(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.c(parcel, 2, this.a);
        r7f.s(parcel, r);
    }
}
