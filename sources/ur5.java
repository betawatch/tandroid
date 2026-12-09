// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ur5 extends c4 {
    public static final Parcelable.Creator<ur5> CREATOR = new mce((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public ur5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        r7f.s(parcel, r);
    }
}
