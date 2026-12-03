// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class g3f extends c4 {
    public static final Parcelable.Creator<g3f> CREATOR = new yse((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = this.a;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        v4f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        v4f.s(parcel, r);
    }
}
