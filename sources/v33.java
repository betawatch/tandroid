// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class v33 extends c4 {
    public static final Parcelable.Creator<v33> CREATOR = new p41((byte) 12);
    public final String a;
    public final Bundle b;

    public v33(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.b(parcel, 2, this.b);
        q9f.s(parcel, r);
    }
}
