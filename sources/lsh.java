// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lsh extends c4 {
    public static final Parcelable.Creator<lsh> CREATOR = new mnh((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public lsh(int i, int i2, float f, int i3) {
        if (i != 1) {
            ej6.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(1);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        n0i.s(parcel, r);
    }
}
