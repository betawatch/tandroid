// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class t23 extends c4 {
    public static final Parcelable.Creator<t23> CREATOR = new e41((byte) 10);
    public final PendingIntent a;
    public final z23 b;

    public t23(PendingIntent pendingIntent, z23 z23Var) {
        this.a = pendingIntent;
        this.b = z23Var;
        if (pendingIntent == null && z23Var == null) {
            nf6.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.k(parcel, 2, this.b, i);
        v4f.s(parcel, r);
    }
}
