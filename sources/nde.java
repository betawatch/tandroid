// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nde extends oqd implements e2g {
    public static final /* synthetic */ int c = 0;
    public final tz b;

    public nde(tz tzVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = tzVar;
    }

    public final void T() {
        this.b.k().a(new awd((Object) this, (byte) 4));
    }

    public final void U(el6 el6Var) {
        tz tzVar = this.b;
        synchronized (tzVar) {
            el6 el6Var2 = (el6) tzVar.c;
            if (el6Var2 != el6Var) {
                el6Var2.b = null;
                tzVar.c = el6Var;
            }
        }
    }

    @Override // oqd
    public final boolean e(Parcel parcel, int i) {
        byte b = 0;
        tz tzVar = this.b;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) z7e.a(parcel, LocationResult.CREATOR);
            z7e.b(parcel);
            tzVar.k().a(new yce(locationResult, b));
            return true;
        }
        byte b2 = 2;
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        z7e.b(parcel);
        tzVar.k().a(new cnd(b2));
        return true;
    }
}
