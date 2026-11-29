// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nfd extends c4 {
    public static final Parcelable.Creator<nfd> CREATOR = new vcd(20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public nfd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        m1f.s(parcel, r);
    }
}
