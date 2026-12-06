// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gi6 extends c4 implements kl9 {
    public static final Parcelable.Creator<gi6> CREATOR = new yhd((byte) 3);
    public final Status a;
    public final hi6 b;

    public gi6(Status status, hi6 hi6Var) {
        this.a = status;
        this.b = hi6Var;
    }

    @Override // kl9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.k(parcel, 2, this.b, i);
        u6f.s(parcel, r);
    }
}
