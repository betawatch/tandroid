// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class itd extends c4 {
    public static final Parcelable.Creator<itd> CREATOR = new wa7((byte) 26);
    public final List a;

    public itd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.h(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
