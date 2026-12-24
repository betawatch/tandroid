// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rp6 extends c4 {
    public static final Parcelable.Creator<rp6> CREATOR = new t0f((byte) 10);
    public String a;
    public sp6 b;
    public n4c c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.k(parcel, 3, this.b, i);
        ucf.k(parcel, 5, this.c, i);
        ucf.s(parcel, r);
    }
}
