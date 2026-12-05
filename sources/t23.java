// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class t23 extends c4 {
    public static final Parcelable.Creator<t23> CREATOR = new f41((byte) 10);
    public final PendingIntent a;
    public final z23 b;

    public t23(PendingIntent pendingIntent, z23 z23Var) {
        this.a = pendingIntent;
        this.b = z23Var;
        if (pendingIntent == null && z23Var == null) {
            zf6.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.k(parcel, 2, this.b, i);
        q6f.s(parcel, r);
    }
}
