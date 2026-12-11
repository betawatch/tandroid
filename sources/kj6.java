// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kj6 extends c4 implements wl9 {
    public static final Parcelable.Creator<kj6> CREATOR = new jid((byte) 3);
    public final Status a;
    public final lj6 b;

    public kj6(Status status, lj6 lj6Var) {
        this.a = status;
        this.b = lj6Var;
    }

    @Override // wl9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 1, this.a, i);
        i7f.k(parcel, 2, this.b, i);
        i7f.s(parcel, r);
    }
}
