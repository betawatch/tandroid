// default package

import android.os.Parcel;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class off extends xrd implements ukf {
    public off() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // xrd
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        mye myeVar = (mye) i9e.a(parcel, mye.CREATOR);
        i9e.b(parcel);
        t(myeVar);
        return true;
    }
}
