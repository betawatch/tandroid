// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class n78 extends c4 {
    public static final Parcelable.Creator<n78> CREATOR = new ffd((byte) 15);
    public int a;
    public Bundle b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        y3f.b(parcel, 3, this.b);
        y3f.s(parcel, r);
    }
}
