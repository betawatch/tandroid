// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class oce extends c4 {
    public static final Parcelable.Creator<oce> CREATOR = new n3e((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = this.a;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        r7f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        r7f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        r7f.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        r7f.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        r7f.q(parcel, 7, 4);
        parcel.writeFloat(f);
        r7f.s(parcel, r);
    }
}
