// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sm6 extends c4 {
    public static final Parcelable.Creator<sm6> CREATOR = new oue((byte) 10);
    public String a;
    public tm6 b;
    public czb c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.k(parcel, 3, this.b, i);
        q6f.k(parcel, 5, this.c, i);
        q6f.s(parcel, r);
    }
}
