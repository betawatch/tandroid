// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class m1e extends ked implements hqf {
    public static final /* synthetic */ int c = 0;
    public final oy b;

    public m1e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new rid((Object) this, (byte) 5));
    }

    public final void U(oe6 oe6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            oe6 oe6Var2 = (oe6) oyVar.c;
            if (oe6Var2 != oe6Var) {
                oe6Var2.b = null;
                oyVar.c = oe6Var;
            }
        }
    }

    @Override // ked
    public final boolean e(Parcel parcel, int i) {
        oy oyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) yvd.a(parcel, LocationResult.CREATOR);
            yvd.b(parcel);
            oyVar.j().a(new mid(locationResult, (byte) 5));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        yvd.b(parcel);
        oyVar.j().a(new pld(b));
        return true;
    }
}
