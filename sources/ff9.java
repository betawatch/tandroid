// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ff9 extends c4 {
    public static final Parcelable.Creator<ff9> CREATOR = new i17((byte) 17);
    public final Bundle a;
    public bt b;

    public ff9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.b(parcel, 2, this.a);
        v4f.s(parcel, r);
    }
}
