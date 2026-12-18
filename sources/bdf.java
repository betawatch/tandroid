// default package

import android.os.Parcel;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class bdf extends jpd implements hif {
    public bdf() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // jpd
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        yve yveVar = (yve) t6e.a(parcel, yve.CREATOR);
        t6e.b(parcel);
        t(yveVar);
        return true;
    }
}
