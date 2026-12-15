// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ggd extends c4 {
    public static final Parcelable.Creator<ggd> CREATOR = new r37((byte) 26);
    public final List a;

    public ggd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o9f.r(parcel, 20293);
        o9f.h(parcel, 1, this.a);
        o9f.s(parcel, r);
    }
}
