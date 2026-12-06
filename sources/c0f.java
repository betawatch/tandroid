// default package

import android.os.Parcel;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class c0f extends gcd implements i5f {
    public c0f() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // gcd
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        zie zieVar = (zie) vtd.a(parcel, zie.CREATOR);
        vtd.b(parcel);
        t(zieVar);
        return true;
    }
}
