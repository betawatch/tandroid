// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class efd extends c4 {
    public static final Parcelable.Creator<efd> CREATOR = new n37((byte) 21);
    public final String a;

    public efd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.s(parcel, r);
    }
}
