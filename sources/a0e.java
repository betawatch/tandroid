// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a0e extends zcd implements wof {
    public static final /* synthetic */ int c = 0;
    public final oy b;

    public a0e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new awd((Object) this, (byte) 1));
    }

    public final void U(td6 td6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            td6 td6Var2 = (td6) oyVar.c;
            if (td6Var2 != td6Var) {
                td6Var2.b = null;
                oyVar.c = td6Var;
            }
        }
    }

    @Override // zcd
    public final boolean e(Parcel parcel, int i) {
        oy oyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) nud.a(parcel, LocationResult.CREATOR);
            nud.b(parcel);
            oyVar.j().a(new dk9((Object) locationResult, (byte) 25));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        nud.b(parcel);
        oyVar.j().a(new dkd(b));
        return true;
    }
}
