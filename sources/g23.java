// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
