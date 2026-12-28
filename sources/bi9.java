// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bi9 extends c4 {
    public static final Parcelable.Creator<bi9> CREATOR = new r37((byte) 17);
    public final Bundle a;
    public bu b;

    public bi9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.b(parcel, 2, this.a);
        wwh.s(parcel, r);
    }
}
