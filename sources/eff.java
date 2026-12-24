// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eff extends c4 {
    public static final Parcelable.Creator<eff> CREATOR = new faf((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public eff(int i, int i2, float f, int i3) {
        if (i != 1) {
            wo6.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(1);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        umf.s(parcel, r);
    }
}
