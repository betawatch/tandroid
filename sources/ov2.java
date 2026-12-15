// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ov2 extends c4 {
    public static final Parcelable.Creator<ov2> CREATOR = new lxe((byte) 24);
    public final cw9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public ov2(cw9 cw9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = cw9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q9f.g(parcel, 4, this.d);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        q9f.g(parcel, 6, this.f);
        q9f.s(parcel, r);
    }
}
