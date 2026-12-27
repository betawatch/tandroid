// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qlg extends c4 {
    public static final Parcelable.Creator<qlg> CREATOR = new mag((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public qlg(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        g6h.s(parcel, r);
    }
}
