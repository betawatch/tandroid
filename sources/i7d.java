// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class i7d extends c4 {
    public static final Parcelable.Creator<i7d> CREATOR = new ejf((byte) 9);
    public String a;
    public String b;
    public n4c c;
    public snc d;
    public snc e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.k(parcel, 4, this.c, i);
        ucf.k(parcel, 5, this.d, i);
        ucf.k(parcel, 6, this.e, i);
        ucf.s(parcel, r);
    }
}
