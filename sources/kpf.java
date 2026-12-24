// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kpf extends c4 {
    public static final Parcelable.Creator<kpf> CREATOR = new ejf(11);
    public final float a;
    public final int b;

    public kpf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        ucf.s(parcel, r);
    }
}
