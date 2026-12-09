// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sk2 extends c4 {
    public static final Parcelable.Creator<sk2> CREATOR = new p41((byte) 8);
    public final boolean a;

    public sk2(boolean z) {
        this.a = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        r7f.s(parcel, r);
    }
}
