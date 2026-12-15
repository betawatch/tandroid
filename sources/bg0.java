// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bg0 extends c4 {
    public static final Parcelable.Creator<bg0> CREATOR = new xde((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = this.a;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        c9f.l(parcel, 3, this.b);
        c9f.l(parcel, 4, this.c);
        c9f.l(parcel, 5, this.d);
        c9f.s(parcel, r);
    }
}
