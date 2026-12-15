// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ov5 extends c4 {
    public static final Parcelable.Creator<ov5> CREATOR = new p41((byte) 22);
    public final Bundle a;

    public ov5(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.b(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
