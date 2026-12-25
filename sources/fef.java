// default package

import android.os.Parcel;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class fef extends oqd implements ljf {
    public fef() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // oqd
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        dxe dxeVar = (dxe) z7e.a(parcel, dxe.CREATOR);
        z7e.b(parcel);
        t(dxeVar);
        return true;
    }
}
