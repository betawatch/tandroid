// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ukf extends c4 {
    public static final Parcelable.Creator<ukf> CREATOR = new wnf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static ukf b(wn3 wn3Var) {
        ukf ukfVar = new ukf();
        rd0 rd0Var = (rd0) wn3Var.b;
        ukfVar.a = rd0Var.a;
        ukfVar.b = rd0Var.b;
        ukfVar.e = rd0Var.c;
        ukfVar.c = 0;
        ukfVar.d = 0L;
        return ukfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = this.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        m1f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        m1f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        m1f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        m1f.s(parcel, r);
    }
}
