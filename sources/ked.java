// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ked extends c4 {
    public static final Parcelable.Creator<ked> CREATOR = new jcd((byte) 12);
    public final int a;
    public final ru2 b;
    public final ted c;

    public ked(int i, ru2 ru2Var, ted tedVar) {
        this.a = i;
        this.b = ru2Var;
        this.c = tedVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.k(parcel, 2, this.b, i);
        v4f.k(parcel, 3, this.c, i);
        v4f.s(parcel, r);
    }
}
