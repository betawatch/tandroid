// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tpi extends e4 {
    public static final Parcelable.Creator<tpi> CREATOR = new vsi((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static tpi b(qg2 qg2Var) {
        tpi tpiVar = new tpi();
        ke0 ke0Var = (ke0) qg2Var.b;
        tpiVar.a = ke0Var.a;
        tpiVar.b = ke0Var.b;
        tpiVar.e = ke0Var.c;
        tpiVar.c = 0;
        tpiVar.d = 0L;
        return tpiVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        int i2 = this.a;
        c9i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        c9i.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        c9i.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        c9i.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        c9i.q(parcel, 6, 4);
        parcel.writeInt(i5);
        c9i.s(parcel, r);
    }
}
