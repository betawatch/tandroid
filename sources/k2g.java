// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k2g extends e4 {
    public static final Parcelable.Creator<k2g> CREATOR = new kdi((byte) 9);
    public String a;
    public String b;
    public nye c;
    public thf d;
    public thf e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.k(parcel, 4, this.c, i);
        o8i.k(parcel, 5, this.d, i);
        o8i.k(parcel, 6, this.e, i);
        o8i.s(parcel, r);
    }
}
