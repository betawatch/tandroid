// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oc9 extends c4 {
    public static final Parcelable.Creator<oc9> CREATOR = new jz6((byte) 17);
    public final Bundle a;
    public qt b;

    public oc9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.b(parcel, 2, this.a);
        m1f.s(parcel, r);
    }
}
