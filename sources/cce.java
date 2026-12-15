// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cce extends c4 {
    public static final Parcelable.Creator<cce> CREATOR = new m5e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public cce(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 3, this.b, i | 1);
        q9f.s(parcel, r);
    }
}
