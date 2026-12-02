// default package

import android.os.Parcel;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class iye extends mad implements o3f {
    public iye() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // mad
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        fhe fheVar = (fhe) bsd.a(parcel, fhe.CREATOR);
        bsd.b(parcel);
        t(fheVar);
        return true;
    }
}
