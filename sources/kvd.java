// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kvd extends j8d implements gkf {
    public static final /* synthetic */ int c = 0;
    public final qx b;

    public kvd(qx qxVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = qxVar;
    }

    public final void T() {
        this.b.j().a(new d39(this, (byte) 29));
    }

    public final void U(ga6 ga6Var) {
        qx qxVar = this.b;
        synchronized (qxVar) {
            ga6 ga6Var2 = (ga6) qxVar.c;
            if (ga6Var2 != ga6Var) {
                ga6Var2.b = null;
                qxVar.c = ga6Var;
            }
        }
    }

    @Override // j8d
    public final boolean e(Parcel parcel, int i) {
        byte b = 0;
        qx qxVar = this.b;
        byte b2 = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) xpd.a(parcel, LocationResult.CREATOR);
            xpd.b(parcel);
            qxVar.j().a(new vud(locationResult, b));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        xpd.b(parcel);
        qxVar.j().a(new nfd(b2));
        return true;
    }
}
