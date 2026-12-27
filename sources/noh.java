// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class noh extends c4 {
    public static final Parcelable.Creator<noh> CREATOR = new qrh((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static noh b(t63 t63Var) {
        noh nohVar = new noh();
        jf0 jf0Var = (jf0) t63Var.b;
        nohVar.a = jf0Var.a;
        nohVar.b = jf0Var.b;
        nohVar.e = jf0Var.c;
        nohVar.c = 0;
        nohVar.d = 0L;
        return nohVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        g6h.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        g6h.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        g6h.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        g6h.q(parcel, 6, 4);
        parcel.writeInt(i5);
        g6h.s(parcel, r);
    }
}
