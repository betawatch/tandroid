// default package

import android.os.Parcel;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class c0i extends tcg implements i5i {
    public c0i() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // tcg
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        bjh bjhVar = (bjh) ztg.a(parcel, bjh.CREATOR);
        ztg.b(parcel);
        t(bjhVar);
        return true;
    }
}
