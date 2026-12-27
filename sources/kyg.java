// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kyg extends c4 {
    public static final Parcelable.Creator<kyg> CREATOR = new ltg((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public kyg(int i, int i2, float f, int i3) {
        if (i != 1) {
            po6.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(1);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        g6h.s(parcel, r);
    }
}
