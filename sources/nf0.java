// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class nf0 extends c4 {
    public static final Parcelable.Creator<nf0> CREATOR = new y9e((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public mf0 f;
    public mf0 h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        v4f.l(parcel, 5, this.d);
        v4f.l(parcel, 6, this.e);
        v4f.k(parcel, 7, this.f, i);
        v4f.k(parcel, 8, this.h, i);
        v4f.s(parcel, r);
    }
}
