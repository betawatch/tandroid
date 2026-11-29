// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ap7 extends c4 {
    public static final Parcelable.Creator<ap7> CREATOR = new wnf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public ap7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m1f.l(parcel, 4, this.c);
        m1f.s(parcel, r);
    }
}
