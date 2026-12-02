// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class c9e extends c4 {
    public static final Parcelable.Creator<c9e> CREATOR = new a0e((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        y3f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        y3f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        y3f.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        y3f.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        y3f.q(parcel, 7, 4);
        parcel.writeFloat(f);
        y3f.s(parcel, r);
    }
}
