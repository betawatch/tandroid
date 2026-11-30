// default package

import android.os.Parcel;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class hwe extends j8d implements n1f {
    public hwe() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // j8d
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        dfe dfeVar = (dfe) xpd.a(parcel, dfe.CREATOR);
        xpd.b(parcel);
        t(dfeVar);
        return true;
    }
}
