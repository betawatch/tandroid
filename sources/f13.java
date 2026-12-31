// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class f13 extends e4 {
    public static final Parcelable.Creator<f13> CREATOR = new m41((byte) 10);
    public final PendingIntent a;
    public final l13 b;

    public f13(PendingIntent pendingIntent, l13 l13Var) {
        this.a = pendingIntent;
        this.b = l13Var;
        if (pendingIntent == null && l13Var == null) {
            qf6.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.k(parcel, 2, this.b, i);
        o8i.s(parcel, r);
    }
}
