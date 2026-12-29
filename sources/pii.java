// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pii extends c4 {
    public static final Parcelable.Creator<pii> CREATOR = new rli((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static pii b(cl2 cl2Var) {
        pii piiVar = new pii();
        qe0 qe0Var = (qe0) cl2Var.b;
        piiVar.a = qe0Var.a;
        piiVar.b = qe0Var.b;
        piiVar.e = qe0Var.c;
        piiVar.c = 0;
        piiVar.d = 0L;
        return piiVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = this.a;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        n0i.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        n0i.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        n0i.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        n0i.q(parcel, 6, 4);
        parcel.writeInt(i5);
        n0i.s(parcel, r);
    }
}
