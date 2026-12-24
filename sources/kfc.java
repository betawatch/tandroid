// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kfc extends c4 {
    public static final Parcelable.Creator<kfc> CREATOR = new ynd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        int i2 = this.a;
        ucf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        ucf.l(parcel, 2, this.b);
        ucf.l(parcel, 3, this.c);
        ucf.s(parcel, r);
    }
}
