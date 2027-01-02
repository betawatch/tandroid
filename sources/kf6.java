// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kf6 extends e4 implements ve9 {
    public static final Parcelable.Creator<kf6> CREATOR = new jig((byte) 3);
    public final Status a;
    public final lf6 b;

    public kf6(Status status, lf6 lf6Var) {
        this.a = status;
        this.b = lf6Var;
    }

    @Override // ve9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 1, this.a, i);
        c9i.k(parcel, 2, this.b, i);
        c9i.s(parcel, r);
    }
}
