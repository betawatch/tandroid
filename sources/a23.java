// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class a23 extends c4 {
    public static final Parcelable.Creator<a23> CREATOR = new s31((byte) 10);
    public final PendingIntent a;
    public final g23 b;

    public a23(PendingIntent pendingIntent, g23 g23Var) {
        this.a = pendingIntent;
        this.b = g23Var;
        if (pendingIntent == null && g23Var == null) {
            te6.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.k(parcel, 2, this.b, i);
        y3f.s(parcel, r);
    }
}
