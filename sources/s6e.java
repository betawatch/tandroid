// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class s6e extends c4 {
    public static final Parcelable.Creator<s6e> CREATOR = new k5e((byte) 3);
    public final int a;
    public final kod b;

    public s6e(int i, kod kodVar) {
        this.a = i;
        this.b = kodVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.k(parcel, 3, this.b, i);
        o9f.s(parcel, r);
    }
}
