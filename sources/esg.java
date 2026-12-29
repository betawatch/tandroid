// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class esg extends h5g implements vgi {
    public static final /* synthetic */ int c = 0;
    public final cz b;

    public esg(cz czVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = czVar;
    }

    public final void T() {
        this.b.j().a(new q8b((Object) this, (byte) 18));
    }

    public final void U(ze6 ze6Var) {
        cz czVar = this.b;
        synchronized (czVar) {
            ze6 ze6Var2 = (ze6) czVar.c;
            if (ze6Var2 != ze6Var) {
                ze6Var2.b = null;
                czVar.c = ze6Var;
            }
        }
    }

    @Override // h5g
    public final boolean e(Parcel parcel, int i) {
        cz czVar = this.b;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) rmg.a(parcel, LocationResult.CREATOR);
            rmg.b(parcel);
            czVar.j().a(new whe(locationResult, (byte) 13));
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
        rmg.b(parcel);
        czVar.j().a(new v1g(b));
        return true;
    }
}
