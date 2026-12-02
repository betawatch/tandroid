// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class oxd extends mad implements jmf {
    public static final /* synthetic */ int c = 0;
    public final dy b;

    public oxd(dy dyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = dyVar;
    }

    public final void T() {
        this.b.j().a(new v59(this, (byte) 28));
    }

    public final void U(yb6 yb6Var) {
        dy dyVar = this.b;
        synchronized (dyVar) {
            yb6 yb6Var2 = (yb6) dyVar.c;
            if (yb6Var2 != yb6Var) {
                yb6Var2.b = null;
                dyVar.c = yb6Var;
            }
        }
    }

    @Override // mad
    public final boolean e(Parcel parcel, int i) {
        dy dyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) bsd.a(parcel, LocationResult.CREATOR);
            bsd.b(parcel);
            dyVar.j().a(new yc9((Object) locationResult, (byte) 25));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        bsd.b(parcel);
        dyVar.j().a(new qhd(b));
        return true;
    }
}
