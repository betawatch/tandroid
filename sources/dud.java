// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dud extends d7d implements ajf {
    public static final /* synthetic */ int c = 0;
    public final ry b;

    public dud(ry ryVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = ryVar;
    }

    public final void T() {
        this.b.j().a(new e29(this, (byte) 29));
    }

    public final void U(y96 y96Var) {
        ry ryVar = this.b;
        synchronized (ryVar) {
            y96 y96Var2 = (y96) ryVar.c;
            if (y96Var2 != y96Var) {
                y96Var2.b = null;
                ryVar.c = y96Var;
            }
        }
    }

    @Override // d7d
    public final boolean e(Parcel parcel, int i) {
        byte b = 0;
        ry ryVar = this.b;
        byte b2 = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) rod.a(parcel, LocationResult.CREATOR);
            rod.b(parcel);
            ryVar.j().a(new ptd(locationResult, b));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        rod.b(parcel);
        ryVar.j().a(new hed(b2));
        return true;
    }
}
