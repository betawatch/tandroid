// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class olf extends c4 {
    public static final Parcelable.Creator<olf> CREATOR = new iff(11);
    public final float a;
    public final int b;

    public olf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9f.s(parcel, r);
    }
}
