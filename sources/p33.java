// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class p33 extends c4 {
    public static final Parcelable.Creator<p33> CREATOR = new p41((byte) 10);
    public final PendingIntent a;
    public final v33 b;

    public p33(PendingIntent pendingIntent, v33 v33Var) {
        this.a = pendingIntent;
        this.b = v33Var;
        if (pendingIntent == null && v33Var == null) {
            hi6.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 1, this.a, i);
        o9f.k(parcel, 2, this.b, i);
        o9f.s(parcel, r);
    }
}
