// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nye extends e4 {
    public static final Parcelable.Creator<nye> CREATOR = new avh(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        long j = this.a;
        o8i.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        o8i.q(parcel, 3, 8);
        parcel.writeLong(j2);
        o8i.s(parcel, r);
    }
}
