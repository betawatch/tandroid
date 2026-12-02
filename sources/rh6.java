// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rh6 extends c4 {
    public static final Parcelable.Creator<rh6> CREATOR = new egd((byte) 8);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public rh6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        w4f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        w4f.s(parcel, r);
    }
}
