// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class si9 extends c4 {
    public static final Parcelable.Creator<si9> CREATOR = new n37((byte) 17);
    public final Bundle a;
    public pt b;

    public si9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.b(parcel, 2, this.a);
        c9f.s(parcel, r);
    }
}
