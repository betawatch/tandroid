// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ozc extends c4 {
    public static final Parcelable.Creator<ozc> CREATOR = new lbf((byte) 9);
    public String a;
    public String b;
    public mxb c;
    public rgc d;
    public rgc e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.k(parcel, 4, this.c, i);
        w4f.k(parcel, 5, this.d, i);
        w4f.k(parcel, 6, this.e, i);
        w4f.s(parcel, r);
    }
}
