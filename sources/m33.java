// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class m33 extends c4 {
    public static final Parcelable.Creator<m33> CREATOR = new m41((byte) 10);
    public final PendingIntent a;
    public final r33 b;

    public m33(PendingIntent pendingIntent, r33 r33Var) {
        this.a = pendingIntent;
        this.b = r33Var;
        if (pendingIntent == null && r33Var == null) {
            vi6.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 1, this.a, i);
        vcf.k(parcel, 2, this.b, i);
        vcf.s(parcel, r);
    }
}
