// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class nbd implements zbd {
    public final bcd a;

    public nbd(bcd bcdVar) {
        this.a = bcdVar;
    }

    @Override // zbd
    public final void I0(int i) {
        bcd bcdVar = this.a;
        bcdVar.h();
        bcdVar.p.C0(i);
    }

    @Override // zbd
    public final ug0 c(ug0 ug0Var) {
        bcd bcdVar = this.a;
        try {
            wbd wbdVar = bcdVar.o;
            t07 t07Var = wbdVar.N;
            ((Set) t07Var.b).add(ug0Var);
            ug0Var.g.set((ucd) t07Var.c);
            wn wnVar = ug0Var.o;
            s25 s25Var = (s25) wbdVar.F.get(wnVar);
            x1f.i(s25Var, "Appropriate Api was not requested.");
            if (!s25Var.q() && bcdVar.i.containsKey(wnVar)) {
                ug0Var.o(new Status(17, null, null, null));
                return ug0Var;
            }
            try {
                ug0Var.n(s25Var);
            } catch (DeadObjectException e) {
                ug0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                ug0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return ug0Var;
        } catch (DeadObjectException unused) {
            mbd mbdVar = new mbd(this, this);
            ubd ubdVar = bcdVar.e;
            ubdVar.sendMessage(ubdVar.obtainMessage(1, mbdVar));
            return ug0Var;
        }
    }

    @Override // zbd
    public final boolean p1() {
        bcd bcdVar = this.a;
        bcdVar.o.getClass();
        bcdVar.h();
        return true;
    }

    @Override // zbd
    public final void K1() {
    }

    @Override // zbd
    public final void a() {
    }

    @Override // zbd
    public final void J(Bundle bundle) {
    }

    @Override // zbd
    public final void A1(zt2 zt2Var, yn ynVar, boolean z) {
    }
}
