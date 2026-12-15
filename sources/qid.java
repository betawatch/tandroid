// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qid extends c4 {
    public static final Parcelable.Creator<qid> CREATOR = new vgd((byte) 11);
    public final int a;
    public final fjd b;

    public qid(int i, fjd fjdVar) {
        this.a = i;
        this.b = fjdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 2, this.b, i);
        q9f.s(parcel, r);
    }
}
