// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class i5e extends hid implements duf {
    public static final /* synthetic */ int c = 0;
    public final oy b;

    public i5e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new rdd((Object) this, (byte) 8));
    }

    public final void U(ff6 ff6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            ff6 ff6Var2 = (ff6) oyVar.c;
            if (ff6Var2 != ff6Var) {
                ff6Var2.b = null;
                oyVar.c = ff6Var;
            }
        }
    }

    @Override // hid
    public final boolean e(Parcel parcel, int i) {
        oy oyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) wzd.a(parcel, LocationResult.CREATOR);
            wzd.b(parcel);
            oyVar.j().a(new dgd(locationResult, (byte) 6));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        wzd.b(parcel);
        oyVar.j().a(new kpd(b));
        return true;
    }
}
