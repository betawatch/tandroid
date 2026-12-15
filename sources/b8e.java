// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b8e extends c4 {
    public static final Parcelable.Creator<b8e> CREATOR = new y4e((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public b8e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9f.s(parcel, r);
    }
}
