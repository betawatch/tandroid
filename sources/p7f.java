// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class p7f extends c4 {
    public static final Parcelable.Creator<p7f> CREATOR = new hxe((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        int i2 = this.a;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        m9f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        m9f.s(parcel, r);
    }
}
