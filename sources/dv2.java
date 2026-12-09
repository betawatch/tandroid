// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dv2 extends c4 {
    public static final Parcelable.Creator<dv2> CREATOR = new mve((byte) 24);
    public final yu9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public dv2(yu9 yu9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = yu9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        r7f.g(parcel, 4, this.d);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        r7f.g(parcel, 6, this.f);
        r7f.s(parcel, r);
    }
}
