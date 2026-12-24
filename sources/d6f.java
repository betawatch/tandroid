// default package

import android.os.Parcel;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class d6f extends hid implements jbf {
    public d6f() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // hid
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        ape apeVar = (ape) wzd.a(parcel, ape.CREATOR);
        wzd.b(parcel);
        t(apeVar);
        return true;
    }
}
