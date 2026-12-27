// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class obf implements acf {
    public final ccf a;

    public obf(ccf ccfVar) {
        this.a = ccfVar;
    }

    @Override // acf
    public final cj0 b(cj0 cj0Var) {
        ccf ccfVar = this.a;
        try {
            xbf xbfVar = ccfVar.o;
            ea7 ea7Var = xbfVar.Q;
            ((Set) ea7Var.b).add(cj0Var);
            cj0Var.g.set((vcf) ea7Var.c);
            xp xpVar = cj0Var.o;
            rb5 rb5Var = (rb5) xbfVar.I.get(xpVar);
            t2h.i(rb5Var, "Appropriate Api was not requested.");
            if (!rb5Var.q() && ccfVar.i.containsKey(xpVar)) {
                cj0Var.o(new Status(17, null, null, null));
                return cj0Var;
            }
            try {
                cj0Var.n(rb5Var);
            } catch (DeadObjectException e) {
                cj0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                cj0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return cj0Var;
        } catch (DeadObjectException unused) {
            nbf nbfVar = new nbf(this, this);
            vbf vbfVar = ccfVar.e;
            vbfVar.sendMessage(vbfVar.obtainMessage(1, nbfVar));
            return cj0Var;
        }
    }

    @Override // acf
    public final void j(int i) {
        ccf ccfVar = this.a;
        ccfVar.h();
        ccfVar.p.s(i);
    }

    @Override // acf
    public final boolean z() {
        ccf ccfVar = this.a;
        ccfVar.o.getClass();
        ccfVar.h();
        return true;
    }

    @Override // acf
    public final void B() {
    }

    @Override // acf
    public final void a() {
    }

    @Override // acf
    public final void f(Bundle bundle) {
    }

    @Override // acf
    public final void A(mx2 mx2Var, zp zpVar, boolean z) {
    }
}
