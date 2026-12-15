// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jk6 extends c4 implements en9 {
    public static final Parcelable.Creator<jk6> CREATOR = new okd((byte) 3);
    public final Status a;
    public final kk6 b;

    public jk6(Status status, kk6 kk6Var) {
        this.a = status;
        this.b = kk6Var;
    }

    @Override // en9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 1, this.a, i);
        o9f.k(parcel, 2, this.b, i);
        o9f.s(parcel, r);
    }
}
