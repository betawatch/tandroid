// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class u23 extends c4 {
    public static final Parcelable.Creator<u23> CREATOR = new f41((byte) 10);
    public final PendingIntent a;
    public final a33 b;

    public u23(PendingIntent pendingIntent, a33 a33Var) {
        this.a = pendingIntent;
        this.b = a33Var;
        if (pendingIntent == null && a33Var == null) {
            pf6.i("pendingIntent or createCredentialResponse must be specified.");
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
