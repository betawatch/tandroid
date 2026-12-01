// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class owd extends n9d implements jlf {
    public static final /* synthetic */ int c = 0;
    public final px b;

    public owd(px pxVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = pxVar;
    }

    public final void T() {
        this.b.j().a(new osd((Object) this, (byte) 1));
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

    @Override // n9d
    public final boolean e(Parcel parcel, int i) {
        byte b = 2;
        px pxVar = this.b;
        byte b2 = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) brd.a(parcel, LocationResult.CREATOR);
            brd.b(parcel);
            pxVar.j().a(new zed(locationResult, b));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        brd.b(parcel);
        pxVar.j().a(new rgd(b2));
        return true;
    }
}
