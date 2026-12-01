// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class fle extends c4 {
    public static final Parcelable.Creator<fle> CREATOR = new a9e((byte) 17);
    public final int a;
    public final tzd b;

    public fle(int i, tzd tzdVar) {
        this.a = i;
        this.b = tzdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.k(parcel, 3, this.b, i);
        y3f.s(parcel, r);
    }
}
