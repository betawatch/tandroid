// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qqd extends c4 {
    public static final Parcelable.Creator<qqd> CREATOR = new ynd(20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public qqd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        ucf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        ucf.s(parcel, r);
    }
}
