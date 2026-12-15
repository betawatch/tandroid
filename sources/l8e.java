// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class l8e extends c4 {
    public static final Parcelable.Creator<l8e> CREATOR = new i5e((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public l8e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m9f.s(parcel, r);
    }
}
