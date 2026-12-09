// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lj6 extends c4 implements em9 {
    public static final Parcelable.Creator<lj6> CREATOR = new rid((byte) 3);
    public final Status a;
    public final mj6 b;

    public lj6(Status status, mj6 mj6Var) {
        this.a = status;
        this.b = mj6Var;
    }

    @Override // em9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.k(parcel, 2, this.b, i);
        r7f.s(parcel, r);
    }
}
