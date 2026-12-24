// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class n4c extends c4 {
    public static final Parcelable.Creator<n4c> CREATOR = new t0f(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        long j = this.a;
        ucf.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        ucf.q(parcel, 3, 8);
        parcel.writeLong(j2);
        ucf.s(parcel, r);
    }
}
