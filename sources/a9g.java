// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a9g extends c4 {
    public static final Parcelable.Creator<a9g> CREATOR = new f7g((byte) 11);
    public final int a;
    public final p9g b;

    public a9g(int i, p9g p9gVar) {
        this.a = i;
        this.b = p9gVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.k(parcel, 2, this.b, i);
        n0i.s(parcel, r);
    }
}
