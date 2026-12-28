// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class log extends n1g implements bdi {
    public static final /* synthetic */ int c = 0;
    public final cz b;

    public log(cz czVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = czVar;
    }

    public final void T() {
        this.b.j().a(new x6b((Object) this, (byte) 18));
    }

    public final void U(ve6 ve6Var) {
        cz czVar = this.b;
        synchronized (czVar) {
            ve6 ve6Var2 = (ve6) czVar.c;
            if (ve6Var2 != ve6Var) {
                ve6Var2.b = null;
                czVar.c = ve6Var;
            }
        }
    }

    @Override // n1g
    public final boolean e(Parcel parcel, int i) {
        cz czVar = this.b;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) xig.a(parcel, LocationResult.CREATOR);
            xig.b(parcel);
            czVar.j().a(new afe(locationResult, (byte) 13));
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
        xig.b(parcel);
        czVar.j().a(new byf(b));
        return true;
    }
}
