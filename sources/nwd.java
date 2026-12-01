// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nwd extends m9d implements ilf {
    public static final /* synthetic */ int c = 0;
    public final px b;

    public nwd(px pxVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = pxVar;
    }

    public final void T() {
        this.b.j().a(new nsd((Object) this, (byte) 1));
    }

    public final void U(eb6 eb6Var) {
        px pxVar = this.b;
        synchronized (pxVar) {
            eb6 eb6Var2 = (eb6) pxVar.c;
            if (eb6Var2 != eb6Var) {
                eb6Var2.b = null;
                pxVar.c = eb6Var;
            }
        }
    }

    @Override // m9d
    public final boolean e(Parcel parcel, int i) {
        byte b = 2;
        px pxVar = this.b;
        byte b2 = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) ard.a(parcel, LocationResult.CREATOR);
            ard.b(parcel);
            pxVar.j().a(new yed(locationResult, b));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        ard.b(parcel);
        pxVar.j().a(new qgd(b2));
        return true;
    }
}
