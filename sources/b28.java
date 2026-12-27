// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b28 extends c4 {
    public static final Parcelable.Creator<b28> CREATOR = new bqh((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public b28(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        s4h.l(parcel, 4, this.c);
        s4h.s(parcel, r);
    }
}
