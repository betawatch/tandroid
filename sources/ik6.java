// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ik6 extends c4 implements dn9 {
    public static final Parcelable.Creator<ik6> CREATOR = new mkd((byte) 3);
    public final Status a;
    public final jk6 b;

    public ik6(Status status, jk6 jk6Var) {
        this.a = status;
        this.b = jk6Var;
    }

    @Override // dn9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 1, this.a, i);
        m9f.k(parcel, 2, this.b, i);
        m9f.s(parcel, r);
    }
}
