// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ree extends c4 {
    public static final Parcelable.Creator<ree> CREATOR = new u8e((byte) 24);
    public final int a;
    public final n8e b;

    public ree(int i, n8e n8eVar) {
        this.a = i;
        this.b = n8eVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.k(parcel, 3, this.b, i);
        ucf.s(parcel, r);
    }
}
