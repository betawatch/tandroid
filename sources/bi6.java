// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bi6 extends c4 implements zk9 {
    public static final Parcelable.Creator<bi6> CREATOR = new shd((byte) 3);
    public final Status a;
    public final ci6 b;

    public bi6(Status status, ci6 ci6Var) {
        this.a = status;
        this.b = ci6Var;
    }

    @Override // zk9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.k(parcel, 2, this.b, i);
        q6f.s(parcel, r);
    }
}
