// default package

import android.os.Parcel;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
