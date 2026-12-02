// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mdd extends c4 {
    public static final Parcelable.Creator<mdd> CREATOR = new lbd((byte) 12);
    public final int a;
    public final zt2 b;
    public final vdd c;

    public mdd(int i, zt2 zt2Var, vdd vddVar) {
        this.a = i;
        this.b = zt2Var;
        this.c = vddVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.k(parcel, 2, this.b, i);
        y3f.k(parcel, 3, this.c, i);
        y3f.s(parcel, r);
    }
}
