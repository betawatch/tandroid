// default package

import android.os.Parcel;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class bph extends n1g implements huh {
    public bph() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // n1g
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        a8h a8hVar = (a8h) xig.a(parcel, a8h.CREATOR);
        xig.b(parcel);
        t(a8hVar);
        return true;
    }
}
