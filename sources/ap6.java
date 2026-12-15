// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ap6 extends c4 {
    public static final Parcelable.Creator<ap6> CREATOR = new hxe((byte) 10);
    public String a;
    public bp6 b;
    public w1c c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.k(parcel, 3, this.b, i);
        m9f.k(parcel, 5, this.c, i);
        m9f.s(parcel, r);
    }
}
