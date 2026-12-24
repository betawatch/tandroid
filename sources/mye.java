// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mye extends c4 implements vv9 {
    public static final Parcelable.Creator<mye> CREATOR = new gre(20);
    public final Status a;

    public mye(Status status) {
        this.a = status;
    }

    @Override // vv9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.s(parcel, r);
    }
}
