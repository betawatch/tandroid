// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class p33 extends c4 {
    public static final Parcelable.Creator<p33> CREATOR = new p41((byte) 10);
    public final PendingIntent a;
    public final v33 b;

    public p33(PendingIntent pendingIntent, v33 v33Var) {
        this.a = pendingIntent;
        this.b = v33Var;
        if (pendingIntent == null && v33Var == null) {
            gi6.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 1, this.a, i);
        m9f.k(parcel, 2, this.b, i);
        m9f.s(parcel, r);
    }
}
