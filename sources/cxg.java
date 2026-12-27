// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cxg extends c4 {
    public static final Parcelable.Creator<cxg> CREATOR = new wrg((byte) 17);
    public Bundle a;
    public hg4[] b;
    public int c;
    public ox2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.b(parcel, 1, this.a);
        s4h.o(parcel, 2, this.b, i);
        int i2 = this.c;
        s4h.q(parcel, 3, 4);
        parcel.writeInt(i2);
        s4h.k(parcel, 4, this.d, i);
        s4h.s(parcel, r);
    }
}
