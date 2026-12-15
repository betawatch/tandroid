// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a2c extends c4 {
    public static final Parcelable.Creator<a2c> CREATOR = new lxe(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        long j = this.a;
        q9f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        q9f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        q9f.s(parcel, r);
    }
}
