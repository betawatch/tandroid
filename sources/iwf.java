// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iwf extends c4 {
    public static final Parcelable.Creator<iwf> CREATOR = new cqf(11);
    public final float a;
    public final int b;

    public iwf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.s(parcel, r);
    }
}
