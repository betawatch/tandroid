// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mpe extends c4 {
    public static final Parcelable.Creator<mpe> CREATOR = new hee((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public mpe(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        m9f.s(parcel, r);
    }
}
