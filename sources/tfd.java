// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tfd extends c4 {
    public static final Parcelable.Creator<tfd> CREATOR = new ydd((byte) 11);
    public final int a;
    public final hgd b;

    public tfd(int i, hgd hgdVar) {
        this.a = i;
        this.b = hgdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.k(parcel, 2, this.b, i);
        q6f.s(parcel, r);
    }
}
