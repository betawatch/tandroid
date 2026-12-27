// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cyf extends dbf implements tmh {
    public static final /* synthetic */ int c = 0;
    public final rz b;

    public cyf(rz rzVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = rzVar;
    }

    public final void T() {
        this.b.j().a(new tee((Object) this, (byte) 10));
    }

    public final void U(al6 al6Var) {
        rz rzVar = this.b;
        synchronized (rzVar) {
            al6 al6Var2 = (al6) rzVar.c;
            if (al6Var2 != al6Var) {
                al6Var2.b = null;
                rzVar.c = al6Var;
            }
        }
    }

    @Override // dbf
    public final boolean e(Parcel parcel, int i) {
        byte b = 2;
        rz rzVar = this.b;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) psf.a(parcel, LocationResult.CREATOR);
            psf.b(parcel);
            rzVar.j().a(new tgf(locationResult, b));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        psf.b(parcel);
        rzVar.j().a(new q7f(b));
        return true;
    }
}
