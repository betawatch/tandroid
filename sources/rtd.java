// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rtd extends r6d implements oif {
    public static final /* synthetic */ int c = 0;
    public final qx b;

    public rtd(qx qxVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = qxVar;
    }

    public final void T() {
        this.b.j().a(new t29(this, (byte) 28));
    }

    public final void U(d96 d96Var) {
        qx qxVar = this.b;
        synchronized (qxVar) {
            d96 d96Var2 = (d96) qxVar.c;
            if (d96Var2 != d96Var) {
                d96Var2.b = null;
                qxVar.c = d96Var;
            }
        }
    }

    @Override // r6d
    public final boolean e(Parcel parcel, int i) {
        byte b = 2;
        qx qxVar = this.b;
        byte b2 = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) fod.a(parcel, LocationResult.CREATOR);
            fod.b(parcel);
            qxVar.j().a(new dcd(locationResult, b));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        fod.b(parcel);
        qxVar.j().a(new vdd(b2));
        return true;
    }
}
