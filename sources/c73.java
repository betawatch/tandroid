// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c73 extends c4 {
    public static final Parcelable.Creator<c73> CREATOR = new g51((byte) 14);
    public final Bundle a;

    public c73(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.b(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
