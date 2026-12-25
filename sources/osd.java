// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class osd implements atd {
    public final ctd a;

    public osd(ctd ctdVar) {
        this.a = ctdVar;
    }

    @Override // atd
    public final void E(int i) {
        ctd ctdVar = this.a;
        ctdVar.h();
        ctdVar.p.j(i);
    }

    @Override // atd
    public final boolean Q() {
        ctd ctdVar = this.a;
        ctdVar.o.getClass();
        ctdVar.h();
        return true;
    }

    @Override // atd
    public final fj0 c(fj0 fj0Var) {
        ctd ctdVar = this.a;
        try {
            xsd xsdVar = ctdVar.o;
            la7 la7Var = xsdVar.Q;
            ((Set) la7Var.b).add(fj0Var);
            fj0Var.g.set((vtd) la7Var.c);
            zp zpVar = fj0Var.o;
            vb5 vb5Var = (vb5) xsdVar.I.get(zpVar);
            rjf.i(vb5Var, "Appropriate Api was not requested.");
            if (!vb5Var.q() && ctdVar.i.containsKey(zpVar)) {
                fj0Var.o(new Status(17, null, null, null));
                return fj0Var;
            }
            try {
                fj0Var.n(vb5Var);
            } catch (DeadObjectException e) {
                fj0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                fj0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return fj0Var;
        } catch (DeadObjectException unused) {
            nsd nsdVar = new nsd(this, this);
            vsd vsdVar = ctdVar.e;
            vsdVar.sendMessage(vsdVar.obtainMessage(1, nsdVar));
            return fj0Var;
        }
    }

    @Override // atd
    public final void X() {
    }

    @Override // atd
    public final void b() {
    }

    @Override // atd
    public final void e(Bundle bundle) {
    }

    @Override // atd
    public final void V(tx2 tx2Var, bq bqVar, boolean z) {
    }
}
