// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v2g extends c4 {
    public static final Parcelable.Creator<v2g> CREATOR = new x5g((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static v2g b(re3 re3Var) {
        v2g v2gVar = new v2g();
        le0 le0Var = (le0) re3Var.b;
        v2gVar.a = le0Var.a;
        v2gVar.b = le0Var.b;
        v2gVar.e = le0Var.c;
        v2gVar.c = 0;
        v2gVar.d = 0L;
        return v2gVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = this.a;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        hkf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        hkf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        hkf.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        hkf.q(parcel, 6, 4);
        parcel.writeInt(i5);
        hkf.s(parcel, r);
    }
}
