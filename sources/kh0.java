// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kh0 extends c4 {
    public static final Parcelable.Creator<kh0> CREATOR = new y8g((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        int i2 = this.a;
        s4h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        s4h.l(parcel, 3, this.b);
        s4h.l(parcel, 4, this.c);
        s4h.l(parcel, 5, this.d);
        s4h.s(parcel, r);
    }
}
