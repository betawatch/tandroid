// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qr7 extends c4 {
    public static final Parcelable.Creator<qr7> CREATOR = new erf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public qr7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        v4f.l(parcel, 4, this.c);
        v4f.s(parcel, r);
    }
}
