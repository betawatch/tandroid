// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hm6 extends c4 {
    public static final Parcelable.Creator<hm6> CREATOR = new zse((byte) 10);
    public String a;
    public im6 b;
    public mxb c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.k(parcel, 3, this.b, i);
        w4f.k(parcel, 5, this.c, i);
        w4f.s(parcel, r);
    }
}
