// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dwf extends c4 {
    public static final Parcelable.Creator<dwf> CREATOR = new cqf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public dwf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        hkf.l(parcel, 3, this.c);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        hkf.s(parcel, r);
    }
}
