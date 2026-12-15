// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.b(parcel, 2, this.b);
        c9f.s(parcel, r);
    }
}
