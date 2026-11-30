// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ikf extends c4 {
    public static final Parcelable.Creator<ikf> CREATOR = new knf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static ikf b(zm3 zm3Var) {
        ikf ikfVar = new ikf();
        rc0 rc0Var = (rc0) zm3Var.b;
        ikfVar.a = rc0Var.a;
        ikfVar.b = rc0Var.b;
        ikfVar.e = rc0Var.c;
        ikfVar.c = 0;
        ikfVar.d = 0L;
        return ikfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        int i2 = this.a;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        a1f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        a1f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        a1f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        a1f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        a1f.s(parcel, r);
    }
}
