// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qh6 extends c4 implements tj9 {
    public static final Parcelable.Creator<qh6> CREATOR = new egd((byte) 3);
    public final Status a;
    public final rh6 b;

    public qh6(Status status, rh6 rh6Var) {
        this.a = status;
        this.b = rh6Var;
    }

    @Override // tj9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.k(parcel, 2, this.b, i);
        w4f.s(parcel, r);
    }
}
