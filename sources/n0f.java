// default package

import android.os.Parcel;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class n0f extends scd implements t5f {
    public n0f() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // scd
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        lje ljeVar = (lje) hud.a(parcel, lje.CREATOR);
        hud.b(parcel);
        t(ljeVar);
        return true;
    }
}
