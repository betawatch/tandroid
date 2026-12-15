// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mk6 extends c4 {
    public static final Parcelable.Creator<mk6> CREATOR = new qkd((byte) 8);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public mk6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q9f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        q9f.s(parcel, r);
    }
}
