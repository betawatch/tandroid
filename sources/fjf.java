// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fjf extends c4 {
    public static final Parcelable.Creator<fjf> CREATOR = new zcf(11);
    public final float a;
    public final int b;

    public fjf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q6f.s(parcel, r);
    }
}
