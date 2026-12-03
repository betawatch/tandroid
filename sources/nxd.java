// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nxd extends lad implements imf {
    public static final /* synthetic */ int c = 0;
    public final ey b;

    public nxd(ey eyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = eyVar;
    }

    public final void T() {
        this.b.j().a(new v59(this, (byte) 28));
    }

    public final void U(zb6 zb6Var) {
        ey eyVar = this.b;
        synchronized (eyVar) {
            zb6 zb6Var2 = (zb6) eyVar.c;
            if (zb6Var2 != zb6Var) {
                zb6Var2.b = null;
                eyVar.c = zb6Var;
            }
        }
    }

    @Override // lad
    public final boolean e(Parcel parcel, int i) {
        ey eyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) asd.a(parcel, LocationResult.CREATOR);
            asd.b(parcel);
            eyVar.j().a(new yc9((Object) locationResult, (byte) 25));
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
        eyVar.j().a(new phd(b));
        return true;
    }
}
