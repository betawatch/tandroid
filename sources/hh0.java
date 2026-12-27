// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hh0 extends c4 {
    public static final Parcelable.Creator<hh0> CREATOR = new y8g((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public gh0 f;
    public gh0 h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.l(parcel, 3, this.b);
        s4h.l(parcel, 4, this.c);
        s4h.l(parcel, 5, this.d);
        s4h.l(parcel, 6, this.e);
        s4h.k(parcel, 7, this.f, i);
        s4h.k(parcel, 8, this.h, i);
        s4h.s(parcel, r);
    }
}
