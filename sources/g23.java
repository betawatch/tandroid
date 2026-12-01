// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.b(parcel, 2, this.b);
        x3f.s(parcel, r);
    }
}
