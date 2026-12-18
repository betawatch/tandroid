// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class et7 extends c4 {
    public static final Parcelable.Creator<et7> CREATOR = new k97((byte) 29);
    public final boolean a;
    public final int b;

    public et7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.s(parcel, r);
    }
}
