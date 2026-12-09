// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class q6e extends c4 {
    public static final Parcelable.Creator<q6e> CREATOR = new n3e((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public q6e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        r7f.s(parcel, r);
    }
}
