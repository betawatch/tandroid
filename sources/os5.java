// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class os5 extends c4 {
    public static final Parcelable.Creator<os5> CREATOR = new xde((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public os5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9f.s(parcel, r);
    }
}
