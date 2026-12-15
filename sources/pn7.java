// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pn7 extends c4 {
    public static final Parcelable.Creator<pn7> CREATOR = new vgd((byte) 5);
    public final int a;
    public final boolean b;

    public pn7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q9f.s(parcel, r);
    }
}
