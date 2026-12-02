// default package

import android.os.Parcel;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
