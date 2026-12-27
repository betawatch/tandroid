// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class owf extends o9f implements elh {
    public static final /* synthetic */ int c = 0;
    public final rz b;

    public owf(rz rzVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = rzVar;
    }

    public final void T() {
        this.b.j().a(new hde((Object) this, (byte) 10));
    }

    public final void U(yk6 yk6Var) {
        rz rzVar = this.b;
        synchronized (rzVar) {
            yk6 yk6Var2 = (yk6) rzVar.c;
            if (yk6Var2 != yk6Var) {
                yk6Var2.b = null;
                rzVar.c = yk6Var;
            }
        }
    }

    @Override // o9f
    public final boolean e(Parcel parcel, int i) {
        byte b = 2;
        rz rzVar = this.b;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) arf.a(parcel, LocationResult.CREATOR);
            arf.b(parcel);
            rzVar.j().a(new eff(locationResult, b));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        arf.b(parcel);
        rzVar.j().a(new b6f(b));
        return true;
    }
}
