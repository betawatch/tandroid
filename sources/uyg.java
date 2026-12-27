// default package

import android.os.Parcel;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class uyg extends dbf implements a4h {
    public uyg() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // dbf
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        shg shgVar = (shg) psf.a(parcel, shg.CREATOR);
        psf.b(parcel);
        t(shgVar);
        return true;
    }
}
