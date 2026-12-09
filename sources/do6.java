// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class do6 extends c4 {
    public static final Parcelable.Creator<do6> CREATOR = new mve((byte) 10);
    public String a;
    public eo6 b;
    public d0c c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.k(parcel, 3, this.b, i);
        r7f.k(parcel, 5, this.c, i);
        r7f.s(parcel, r);
    }
}
