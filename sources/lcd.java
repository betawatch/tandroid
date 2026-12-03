// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class lcd implements xcd {
    public final zcd a;

    public lcd(zcd zcdVar) {
        this.a = zcdVar;
    }

    @Override // xcd
    public final void F0(int i) {
        zcd zcdVar = this.a;
        zcdVar.h();
        zcdVar.p.z0(i);
    }

    @Override // xcd
    public final ih0 c(ih0 ih0Var) {
        zcd zcdVar = this.a;
        try {
            ucd ucdVar = zcdVar.o;
            o17 o17Var = ucdVar.N;
            ((Set) o17Var.b).add(ih0Var);
            ih0Var.g.set((sdd) o17Var.c);
            lo loVar = ih0Var.o;
            o35 o35Var = (o35) ucdVar.F.get(loVar);
            u2f.i(o35Var, "Appropriate Api was not requested.");
            if (!o35Var.q() && zcdVar.i.containsKey(loVar)) {
                ih0Var.o(new Status(17, null, null, null));
                return ih0Var;
            }
            try {
                ih0Var.n(o35Var);
            } catch (DeadObjectException e) {
                ih0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                ih0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return ih0Var;
        } catch (DeadObjectException unused) {
            kcd kcdVar = new kcd(this, this);
            scd scdVar = zcdVar.e;
            scdVar.sendMessage(scdVar.obtainMessage(1, kcdVar));
            return ih0Var;
        }
    }

    @Override // xcd
    public final boolean m1() {
        zcd zcdVar = this.a;
        zcdVar.o.getClass();
        zcdVar.h();
        return true;
    }

    @Override // xcd
    public final void H1() {
    }

    @Override // xcd
    public final void a() {
    }

    @Override // xcd
    public final void J(Bundle bundle) {
    }

    @Override // xcd
    public final void x1(su2 su2Var, no noVar, boolean z) {
    }
}
