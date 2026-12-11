// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tzd extends scd implements oof {
    public static final /* synthetic */ int c = 0;
    public final ny b;

    public tzd(ny nyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = nyVar;
    }

    public final void T() {
        this.b.j().a(new ykd((Object) this, (byte) 3));
    }

    public final void U(sd6 sd6Var) {
        ny nyVar = this.b;
        synchronized (nyVar) {
            sd6 sd6Var2 = (sd6) nyVar.c;
            if (sd6Var2 != sd6Var) {
                sd6Var2.b = null;
                nyVar.c = sd6Var;
            }
        }
    }

    @Override // scd
    public final boolean e(Parcel parcel, int i) {
        ny nyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) hud.a(parcel, LocationResult.CREATOR);
            hud.b(parcel);
            nyVar.j().a(new uj9((Object) locationResult, (byte) 25));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        hud.b(parcel);
        nyVar.j().a(new vjd(b));
        return true;
    }
}
