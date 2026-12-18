// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d2f extends c4 {
    public static final Parcelable.Creator<d2f> CREATOR = new roe((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public d2f(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.b);
        hkf.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        hkf.l(parcel, 4, this.a);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        hkf.s(parcel, r);
    }
}
