// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qpe extends c4 {
    public static final Parcelable.Creator<qpe> CREATOR = new lee((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public qpe(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        q9f.s(parcel, r);
    }
}
