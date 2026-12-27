// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qq6 extends c4 implements ru9 {
    public static final Parcelable.Creator<qq6> CREATOR = new kff((byte) 3);
    public final Status a;
    public final rq6 b;

    public qq6(Status status, rq6 rq6Var) {
        this.a = status;
        this.b = rq6Var;
    }

    @Override // ru9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 1, this.a, i);
        s4h.k(parcel, 2, this.b, i);
        s4h.s(parcel, r);
    }
}
