// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tw9 extends c4 {
    public static final Parcelable.Creator<tw9> CREATOR = new zag(17);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public tw9(int i, int i2, int i3, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        n0i.s(parcel, r);
    }
}
