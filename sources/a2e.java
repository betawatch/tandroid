// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a2e extends xed implements vqf {
    public static final /* synthetic */ int c = 0;
    public final oy b;

    public a2e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new ejd((Object) this, (byte) 5));
    }

    public final void U(te6 te6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            te6 te6Var2 = (te6) oyVar.c;
            if (te6Var2 != te6Var) {
                te6Var2.b = null;
                oyVar.c = te6Var;
            }
        }
    }

    @Override // xed
    public final boolean e(Parcel parcel, int i) {
        oy oyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) mwd.a(parcel, LocationResult.CREATOR);
            mwd.b(parcel);
            oyVar.j().a(new zid(locationResult, (byte) 5));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        mwd.b(parcel);
        oyVar.j().a(new cmd(b));
        return true;
    }
}
