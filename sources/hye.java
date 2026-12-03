// default package

import android.os.Parcel;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
