// default package

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dzd extends acd implements xnf {
    public static final /* synthetic */ int c = 0;
    public final ey b;

    public dzd(ey eyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = eyVar;
    }

    public final void T() {
        this.b.j().a(new hkd((Object) this, (byte) 3));
    }

    public final void U(jc6 jc6Var) {
        ey eyVar = this.b;
        synchronized (eyVar) {
            jc6 jc6Var2 = (jc6) eyVar.c;
            if (jc6Var2 != jc6Var) {
                jc6Var2.b = null;
                eyVar.c = jc6Var;
            }
        }
    }

    @Override // acd
    public final boolean e(Parcel parcel, int i) {
        ey eyVar = this.b;
        byte b = 1;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) qtd.a(parcel, LocationResult.CREATOR);
            qtd.b(parcel);
            eyVar.j().a(new mc9((Object) locationResult, (byte) 27));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            T();
            return true;
        }
        qtd.b(parcel);
        eyVar.j().a(new ejd(b));
        return true;
    }
}
