// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class te6 extends c4 implements sg9 {
    public static final Parcelable.Creator<te6> CREATOR = new jcd((byte) 3);
    public final Status a;
    public final ue6 b;

    public te6(Status status, ue6 ue6Var) {
        this.a = status;
        this.b = ue6Var;
    }

    @Override // sg9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.k(parcel, 2, this.b, i);
        a1f.s(parcel, r);
    }
}
