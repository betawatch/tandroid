// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r8d implements d9d {
    public final f9d a;

    public r8d(f9d f9dVar) {
        this.a = f9dVar;
    }

    @Override // d9d
    public final void F0(int i) {
        f9d f9dVar = this.a;
        f9dVar.h();
        f9dVar.p.z0(i);
    }

    @Override // d9d
    public final jg0 c(jg0 jg0Var) {
        f9d f9dVar = this.a;
        try {
            a9d a9dVar = f9dVar.o;
            uy6 uy6Var = a9dVar.N;
            ((Set) uy6Var.b).add(jg0Var);
            jg0Var.g.set((y9d) uy6Var.c);
            wn wnVar = jg0Var.o;
            a15 a15Var = (a15) a9dVar.F.get(wnVar);
            vye.i(a15Var, "Appropriate Api was not requested.");
            if (!a15Var.q() && f9dVar.i.containsKey(wnVar)) {
                jg0Var.o(new Status(17, null, null, null));
                return jg0Var;
            }
            try {
                jg0Var.n(a15Var);
            } catch (DeadObjectException e) {
                jg0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                jg0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return jg0Var;
        } catch (DeadObjectException unused) {
            q8d q8dVar = new q8d(this, this);
            y8d y8dVar = f9dVar.e;
            y8dVar.sendMessage(y8dVar.obtainMessage(1, q8dVar));
            return jg0Var;
        }
    }

    @Override // d9d
    public final boolean m1() {
        f9d f9dVar = this.a;
        f9dVar.o.getClass();
        f9dVar.h();
        return true;
    }

    @Override // d9d
    public final void H1() {
    }

    @Override // d9d
    public final void a() {
    }

    @Override // d9d
    public final void J(Bundle bundle) {
    }

    @Override // d9d
    public final void x1(ft2 ft2Var, yn ynVar, boolean z) {
    }
}
