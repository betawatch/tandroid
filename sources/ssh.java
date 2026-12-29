// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ssh extends c4 {
    public static final Parcelable.Creator<ssh> CREATOR = new mnh((byte) 17);
    public Bundle a;
    public tc4[] b;
    public int c;
    public yu2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.b(parcel, 1, this.a);
        n0i.o(parcel, 2, this.b, i);
        int i2 = this.c;
        n0i.q(parcel, 3, 4);
        parcel.writeInt(i2);
        n0i.k(parcel, 4, this.d, i);
        n0i.s(parcel, r);
    }
}
