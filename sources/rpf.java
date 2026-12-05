// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rpf extends c4 {
    public static final Parcelable.Creator<rpf> CREATOR = new tsf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static rpf b(oo3 oo3Var) {
        rpf rpfVar = new rpf();
        pd0 pd0Var = (pd0) oo3Var.b;
        rpfVar.a = pd0Var.a;
        rpfVar.b = pd0Var.b;
        rpfVar.e = pd0Var.c;
        rpfVar.c = 0;
        rpfVar.d = 0L;
        return rpfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        q6f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        q6f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        q6f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        q6f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        q6f.s(parcel, r);
    }
}
