// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class mcd implements ycd {
    public final add a;

    public mcd(add addVar) {
        this.a = addVar;
    }

    @Override // ycd
    public final void F0(int i) {
        add addVar = this.a;
        addVar.h();
        addVar.p.z0(i);
    }

    @Override // ycd
    public final hh0 c(hh0 hh0Var) {
        add addVar = this.a;
        try {
            vcd vcdVar = addVar.o;
            n17 n17Var = vcdVar.N;
            ((Set) n17Var.b).add(hh0Var);
            hh0Var.g.set((tdd) n17Var.c);
            ko koVar = hh0Var.o;
            n35 n35Var = (n35) vcdVar.F.get(koVar);
            v2f.i(n35Var, "Appropriate Api was not requested.");
            if (!n35Var.q() && addVar.i.containsKey(koVar)) {
                hh0Var.o(new Status(17, null, null, null));
                return hh0Var;
            }
            try {
                hh0Var.n(n35Var);
            } catch (DeadObjectException e) {
                hh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                hh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return hh0Var;
        } catch (DeadObjectException unused) {
            lcd lcdVar = new lcd(this, this);
            tcd tcdVar = addVar.e;
            tcdVar.sendMessage(tcdVar.obtainMessage(1, lcdVar));
            return hh0Var;
        }
    }

    @Override // ycd
    public final boolean m1() {
        add addVar = this.a;
        addVar.o.getClass();
        addVar.h();
        return true;
    }

    @Override // ycd
    public final void H1() {
    }

    @Override // ycd
    public final void a() {
    }

    @Override // ycd
    public final void J(Bundle bundle) {
    }

    @Override // ycd
    public final void x1(ru2 ru2Var, mo moVar, boolean z) {
    }
}
