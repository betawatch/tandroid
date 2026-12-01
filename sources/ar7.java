// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ar7 extends c4 {
    public static final Parcelable.Creator<ar7> CREATOR = new fqf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public ar7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        y3f.l(parcel, 4, this.c);
        y3f.s(parcel, r);
    }
}
