// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ddf implements pdf {
    public final rdf a;

    public ddf(rdf rdfVar) {
        this.a = rdfVar;
    }

    @Override // pdf
    public final cj0 b(cj0 cj0Var) {
        rdf rdfVar = this.a;
        try {
            mdf mdfVar = rdfVar.o;
            sa7 sa7Var = mdfVar.Q;
            ((Set) sa7Var.b).add(cj0Var);
            cj0Var.g.set((kef) sa7Var.c);
            xp xpVar = cj0Var.o;
            sb5 sb5Var = (sb5) mdfVar.I.get(xpVar);
            g4h.i(sb5Var, "Appropriate Api was not requested.");
            if (!sb5Var.q() && rdfVar.i.containsKey(xpVar)) {
                cj0Var.o(new Status(17, null, null, null));
                return cj0Var;
            }
            try {
                cj0Var.n(sb5Var);
            } catch (DeadObjectException e) {
                cj0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                cj0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return cj0Var;
        } catch (DeadObjectException unused) {
            cdf cdfVar = new cdf(this, this);
            kdf kdfVar = rdfVar.e;
            kdfVar.sendMessage(kdfVar.obtainMessage(1, cdfVar));
            return cj0Var;
        }
    }

    @Override // pdf
    public final void j(int i) {
        rdf rdfVar = this.a;
        rdfVar.h();
        rdfVar.p.s(i);
    }

    @Override // pdf
    public final boolean z() {
        rdf rdfVar = this.a;
        rdfVar.o.getClass();
        rdfVar.h();
        return true;
    }

    @Override // pdf
    public final void B() {
    }

    @Override // pdf
    public final void a() {
    }

    @Override // pdf
    public final void f(Bundle bundle) {
    }

    @Override // pdf
    public final void A(nx2 nx2Var, zp zpVar, boolean z) {
    }
}
