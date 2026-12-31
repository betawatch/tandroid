// default package

import android.os.Parcel;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class j0i extends xcg implements p5i {
    public j0i() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // xcg
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        ijh ijhVar = (ijh) gug.a(parcel, ijh.CREATOR);
        gug.b(parcel);
        t(ijhVar);
        return true;
    }
}
