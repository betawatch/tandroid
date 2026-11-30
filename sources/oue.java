// default package

import android.os.Parcel;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class oue extends r6d implements uze {
    public oue() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // r6d
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        jde jdeVar = (jde) fod.a(parcel, jde.CREATOR);
        fod.b(parcel);
        t(jdeVar);
        return true;
    }
}
