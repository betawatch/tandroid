// default package

import android.os.Parcel;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
