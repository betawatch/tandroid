// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mr9 extends c4 {
    public static final Parcelable.Creator<mr9> CREATOR = new wa7((byte) 17);
    public final Bundle a;
    public ru b;

    public mr9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.b(parcel, 2, this.a);
        umf.s(parcel, r);
    }
}
