// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gv7 extends c4 {
    public static final Parcelable.Creator<gv7> CREATOR = new rvf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public gv7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q9f.l(parcel, 4, this.c);
        q9f.s(parcel, r);
    }
}
