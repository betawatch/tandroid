// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class r6e extends c4 {
    public static final Parcelable.Creator<r6e> CREATOR = new a0e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public r6e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.k(parcel, 3, this.b, i | 1);
        y3f.s(parcel, r);
    }
}
