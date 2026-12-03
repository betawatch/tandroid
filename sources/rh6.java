// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rh6 extends c4 implements tj9 {
    public static final Parcelable.Creator<rh6> CREATOR = new dgd((byte) 3);
    public final Status a;
    public final sh6 b;

    public rh6(Status status, sh6 sh6Var) {
        this.a = status;
        this.b = sh6Var;
    }

    @Override // tj9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.k(parcel, 2, this.b, i);
        v4f.s(parcel, r);
    }
}
