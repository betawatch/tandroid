// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lp9 extends c4 {
    public static final Parcelable.Creator<lp9> CREATOR = new jcd(17);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public lp9(int i, int i2, int i3, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        a1f.s(parcel, r);
    }
}
