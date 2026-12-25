// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qfd extends c4 {
    public static final Parcelable.Creator<qfd> CREATOR = new grf((byte) 9);
    public String a;
    public String b;
    public zac c;
    public ruc d;
    public ruc e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.k(parcel, 4, this.c, i);
        nlf.k(parcel, 5, this.d, i);
        nlf.k(parcel, 6, this.e, i);
        nlf.s(parcel, r);
    }
}
