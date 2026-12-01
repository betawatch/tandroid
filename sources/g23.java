// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class g23 extends c4 {
    public static final Parcelable.Creator<g23> CREATOR = new s31((byte) 12);
    public final String a;
    public final Bundle b;

    public g23(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.b(parcel, 2, this.b);
        y3f.s(parcel, r);
    }
}
