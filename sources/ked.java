// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ked extends c4 {
    public static final Parcelable.Creator<ked> CREATOR = new cqf((byte) 9);
    public String a;
    public String b;
    public iac c;
    public stc d;
    public stc e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.k(parcel, 4, this.c, i);
        hkf.k(parcel, 5, this.d, i);
        hkf.k(parcel, 6, this.e, i);
        hkf.s(parcel, r);
    }
}
