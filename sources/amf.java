// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class amf extends c4 {
    public static final Parcelable.Creator<amf> CREATOR = new cpf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static amf b(cn3 cn3Var) {
        amf amfVar = new amf();
        rc0 rc0Var = (rc0) cn3Var.b;
        amfVar.a = rc0Var.a;
        amfVar.b = rc0Var.b;
        amfVar.e = rc0Var.c;
        amfVar.c = 0;
        amfVar.d = 0L;
        return amfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = this.a;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        u2f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        u2f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        u2f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        u2f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        u2f.s(parcel, r);
    }
}
