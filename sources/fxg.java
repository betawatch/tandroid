// default package

import android.os.Parcel;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fxg extends o9f implements l2h {
    public fxg() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // o9f
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        dgg dggVar = (dgg) arf.a(parcel, dgg.CREATOR);
        arf.b(parcel);
        t(dggVar);
        return true;
    }
}
