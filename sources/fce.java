// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fce extends jpd implements b1g {
    public static final /* synthetic */ int c = 0;
    public final ty b;

    public fce(ty tyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = tyVar;
    }

    public final void T() {
        this.b.k().a(new zzb((Object) this, (byte) 14));
    }

    public final void U(xj6 xj6Var) {
        ty tyVar = this.b;
        synchronized (tyVar) {
            xj6 xj6Var2 = (xj6) tyVar.c;
            if (xj6Var2 != xj6Var) {
                xj6Var2.b = null;
                tyVar.c = xj6Var;
            }
        }
    }

    @Override // jpd
    public final boolean e(Parcel parcel, int i) {
        ty tyVar = this.b;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) t6e.a(parcel, LocationResult.CREATOR);
            t6e.b(parcel);
            tyVar.k().a(new d99((Object) locationResult, (byte) 27));
            return true;
        }
        byte b = 2;
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        t6e.b(parcel);
        tyVar.k().a(new wld(b));
        return true;
    }
}
