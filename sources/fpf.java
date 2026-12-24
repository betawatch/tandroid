// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fpf extends c4 {
    public static final Parcelable.Creator<fpf> CREATOR = new ejf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public fpf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        ucf.l(parcel, 3, this.c);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        ucf.s(parcel, r);
    }
}
