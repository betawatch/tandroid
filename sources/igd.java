// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class igd extends c4 {
    public static final Parcelable.Creator<igd> CREATOR = new t37((byte) 26);
    public final List a;

    public igd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.h(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
