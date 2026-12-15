// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class scc extends c4 {
    public static final Parcelable.Creator<scc> CREATOR = new mkd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        int i2 = this.a;
        m9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        m9f.l(parcel, 2, this.b);
        m9f.l(parcel, 3, this.c);
        m9f.s(parcel, r);
    }
}
