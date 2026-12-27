// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oag extends c4 {
    public static final Parcelable.Creator<oag> CREATOR = new n1g((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        g6h.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        g6h.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        g6h.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        g6h.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        g6h.q(parcel, 7, 4);
        parcel.writeFloat(f);
        g6h.s(parcel, r);
    }
}
