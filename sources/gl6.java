// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gl6 extends c4 implements do9 {
    public static final Parcelable.Creator<gl6> CREATOR = new zag((byte) 3);
    public final Status a;
    public final hl6 b;

    public gl6(Status status, hl6 hl6Var) {
        this.a = status;
        this.b = hl6Var;
    }

    @Override // do9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 1, this.a, i);
        n0i.k(parcel, 2, this.b, i);
        n0i.s(parcel, r);
    }
}
