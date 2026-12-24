// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gpe extends c4 {
    public static final Parcelable.Creator<gpe> CREATOR = new hie((byte) 27);
    public final int a;
    public final o1f b;

    public gpe(int i, o1f o1fVar) {
        this.a = i;
        this.b = o1fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 3, this.b, i);
        umf.s(parcel, r);
    }
}
