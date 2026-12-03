// default package

import android.os.Parcel;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class hye extends lad implements n3f {
    public hye() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // lad
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        ehe eheVar = (ehe) asd.a(parcel, ehe.CREATOR);
        asd.b(parcel);
        t(eheVar);
        return true;
    }
}
