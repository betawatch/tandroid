// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class c8d extends c4 {
    public static final Parcelable.Creator<c8d> CREATOR = new qy6((byte) 26);
    public final List a;

    public c8d(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.h(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
