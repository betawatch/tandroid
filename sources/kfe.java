// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kfe extends c4 {
    public static final Parcelable.Creator<kfe> CREATOR = new u8e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public kfe(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.k(parcel, 3, this.b, i | 1);
        ucf.s(parcel, r);
    }
}
