// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dof extends c4 {
    public static final Parcelable.Creator<dof> CREATOR = new frf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static dof b(no3 no3Var) {
        dof dofVar = new dof();
        od0 od0Var = (od0) no3Var.b;
        dofVar.a = od0Var.a;
        dofVar.b = od0Var.b;
        dofVar.e = od0Var.c;
        dofVar.c = 0;
        dofVar.d = 0L;
        return dofVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        int i2 = this.a;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        w4f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        w4f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        w4f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        w4f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        w4f.s(parcel, r);
    }
}
