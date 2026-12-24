// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fve extends c4 {
    public static final Parcelable.Creator<fve> CREATOR = new uhe((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public fve(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.b);
        ucf.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        ucf.l(parcel, 4, this.a);
        ucf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        ucf.s(parcel, r);
    }
}
