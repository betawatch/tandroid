// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class p33 extends c4 {
    public static final Parcelable.Creator<p33> CREATOR = new p41((byte) 10);
    public final PendingIntent a;
    public final v33 b;

    public p33(PendingIntent pendingIntent, v33 v33Var) {
        this.a = pendingIntent;
        this.b = v33Var;
        if (pendingIntent == null && v33Var == null) {
            ji6.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.k(parcel, 2, this.b, i);
        q9f.s(parcel, r);
    }
}
