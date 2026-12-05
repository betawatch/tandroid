// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class s5e extends c4 {
    public static final Parcelable.Creator<s5e> CREATOR = new p2e((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public s5e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q6f.s(parcel, r);
    }
}
