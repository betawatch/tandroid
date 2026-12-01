// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class tyc extends c4 {
    public static final Parcelable.Creator<tyc> CREATOR = new laf((byte) 9);
    public String a;
    public String b;
    public twb c;
    public wfc d;
    public wfc e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.k(parcel, 4, this.c, i);
        y3f.k(parcel, 5, this.d, i);
        y3f.k(parcel, 6, this.e, i);
        y3f.s(parcel, r);
    }
}
