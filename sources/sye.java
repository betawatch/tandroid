// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sye extends c4 {
    public static final Parcelable.Creator<sye> CREATOR = new gah((byte) 9);
    public String a;
    public String b;
    public bud c;
    public tde d;
    public tde e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.l(parcel, 3, this.b);
        s4h.k(parcel, 4, this.c, i);
        s4h.k(parcel, 5, this.d, i);
        s4h.k(parcel, 6, this.e, i);
        s4h.s(parcel, r);
    }
}
