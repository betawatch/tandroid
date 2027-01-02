// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d03 extends e4 {
    public static final Parcelable.Creator<d03> CREATOR = new g41((byte) 10);
    public final PendingIntent a;
    public final i03 b;

    public d03(PendingIntent pendingIntent, i03 i03Var) {
        this.a = pendingIntent;
        this.b = i03Var;
        if (pendingIntent == null && i03Var == null) {
            ld6.l("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 1, this.a, i);
        c9i.k(parcel, 2, this.b, i);
        c9i.s(parcel, r);
    }
}
