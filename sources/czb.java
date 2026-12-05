// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class czb extends c4 {
    public static final Parcelable.Creator<czb> CREATOR = new oue(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        long j = this.a;
        q6f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        q6f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        q6f.s(parcel, r);
    }
}
