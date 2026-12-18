// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rcf extends c4 {
    public static final Parcelable.Creator<rcf> CREATOR = new s7f((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public rcf(int i, int i2, float f, int i3) {
        if (i != 1) {
            nn6.k("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(1);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        hkf.s(parcel, r);
    }
}
