// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lk6 extends c4 implements km9 {
    public static final Parcelable.Creator<lk6> CREATOR = new f7g((byte) 3);
    public final Status a;
    public final mk6 b;

    public lk6(Status status, mk6 mk6Var) {
        this.a = status;
        this.b = mk6Var;
    }

    @Override // km9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.k(parcel, 2, this.b, i);
        wwh.s(parcel, r);
    }
}
