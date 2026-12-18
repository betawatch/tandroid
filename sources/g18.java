// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g18 extends c4 {
    public static final Parcelable.Creator<g18> CREATOR = new x5g((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public g18(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        hkf.l(parcel, 4, this.c);
        hkf.s(parcel, r);
    }
}
