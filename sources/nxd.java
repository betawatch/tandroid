// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nxd extends lad implements imf {
    public static final /* synthetic */ int c = 0;
    public final dy b;

    public nxd(dy dyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = dyVar;
    }

    public final void T() {
        this.b.j().a(new u59(this, (byte) 28));
    }

    public final void U(xb6 xb6Var) {
        dy dyVar = this.b;
        synchronized (dyVar) {
            xb6 xb6Var2 = (xb6) dyVar.c;
            if (xb6Var2 != xb6Var) {
                xb6Var2.b = null;
                dyVar.c = xb6Var;
            }
        }
    }

    @Override // lad
    public final boolean e(Parcel parcel, int i) {
        dy dyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) asd.a(parcel, LocationResult.CREATOR);
            asd.b(parcel);
            dyVar.j().a(new xc9((Object) locationResult, (byte) 25));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        asd.b(parcel);
        dyVar.j().a(new phd(b));
        return true;
    }
}
