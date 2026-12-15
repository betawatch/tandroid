// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class p33 extends c4 {
    public static final Parcelable.Creator<p33> CREATOR = new p41((byte) 10);
    public final PendingIntent a;
    public final v33 b;

    public p33(PendingIntent pendingIntent, v33 v33Var) {
        this.a = pendingIntent;
        this.b = v33Var;
        if (pendingIntent == null && v33Var == null) {
            ei6.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 1, this.a, i);
        c9f.k(parcel, 2, this.b, i);
        c9f.s(parcel, r);
    }
}
