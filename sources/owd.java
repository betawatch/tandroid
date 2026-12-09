// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class owd extends c4 {
    public static final Parcelable.Creator<owd> CREATOR = new eud(13);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public owd(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        r7f.s(parcel, r);
    }
}
