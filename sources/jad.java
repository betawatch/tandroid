// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jad implements vad {
    public final xad a;

    public jad(xad xadVar) {
        this.a = xadVar;
    }

    @Override // vad
    public final void F0(int i) {
        xad xadVar = this.a;
        xadVar.h();
        xadVar.p.z0(i);
    }

    @Override // vad
    public final jg0 c(jg0 jg0Var) {
        xad xadVar = this.a;
        try {
            sad sadVar = xadVar.o;
            vz6 vz6Var = sadVar.N;
            ((Set) vz6Var.b).add(jg0Var);
            jg0Var.g.set((qbd) vz6Var.c);
            xn xnVar = jg0Var.o;
            v15 v15Var = (v15) sadVar.F.get(xnVar);
            r0f.i(v15Var, "Appropriate Api was not requested.");
            if (!v15Var.q() && xadVar.i.containsKey(xnVar)) {
                jg0Var.o(new Status(17, null, null, null));
                return jg0Var;
            }
            try {
                jg0Var.n(v15Var);
            } catch (DeadObjectException e) {
                jg0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                jg0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return jg0Var;
        } catch (DeadObjectException unused) {
            iad iadVar = new iad(this, this);
            qad qadVar = xadVar.e;
            qadVar.sendMessage(qadVar.obtainMessage(1, iadVar));
            return jg0Var;
        }
    }

    @Override // vad
    public final boolean m1() {
        xad xadVar = this.a;
        xadVar.o.getClass();
        xadVar.h();
        return true;
    }

    @Override // vad
    public final void H1() {
    }

    @Override // vad
    public final void a() {
    }

    @Override // vad
    public final void J(Bundle bundle) {
    }

    @Override // vad
    public final void x1(gt2 gt2Var, zn znVar, boolean z) {
    }
}
