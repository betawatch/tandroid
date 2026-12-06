// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hzd extends gcd implements dof {
    public static final /* synthetic */ int c = 0;
    public final jy b;

    public hzd(jy jyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = jyVar;
    }

    public final void T() {
        this.b.j().a(new he9(this, (byte) 28));
    }

    public final void U(oc6 oc6Var) {
        jy jyVar = this.b;
        synchronized (jyVar) {
            oc6 oc6Var2 = (oc6) jyVar.c;
            if (oc6Var2 != oc6Var) {
                oc6Var2.b = null;
                jyVar.c = oc6Var;
            }
        }
    }

    @Override // gcd
    public final boolean e(Parcel parcel, int i) {
        jy jyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) vtd.a(parcel, LocationResult.CREATOR);
            vtd.b(parcel);
            jyVar.j().a(new sg9((Object) locationResult, (byte) 25));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        vtd.b(parcel);
        jyVar.j().a(new kjd(b));
        return true;
    }
}
