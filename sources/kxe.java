// default package

import android.os.Parcel;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class kxe extends n9d implements q2f {
    public kxe() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // n9d
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        gge ggeVar = (gge) brd.a(parcel, gge.CREATOR);
        brd.b(parcel);
        t(ggeVar);
        return true;
    }
}
