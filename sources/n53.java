// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n53 extends c4 {
    public static final Parcelable.Creator<n53> CREATOR = new z51((byte) 10);
    public final PendingIntent a;
    public final t53 b;

    public n53(PendingIntent pendingIntent, t53 t53Var) {
        this.a = pendingIntent;
        this.b = t53Var;
        if (pendingIntent == null && t53Var == null) {
            no6.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 1, this.a, i);
        s4h.k(parcel, 2, this.b, i);
        s4h.s(parcel, r);
    }
}
