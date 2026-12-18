// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class krd implements wrd {
    public final yrd a;

    public krd(yrd yrdVar) {
        this.a = yrdVar;
    }

    @Override // wrd
    public final boolean A() {
        yrd yrdVar = this.a;
        yrdVar.o.getClass();
        yrdVar.h();
        return true;
    }

    @Override // wrd
    public final fi0 b(fi0 fi0Var) {
        yrd yrdVar = this.a;
        try {
            trd trdVar = yrdVar.o;
            o97 o97Var = trdVar.Q;
            ((Set) o97Var.a).add(fi0Var);
            fi0Var.g.set((rsd) o97Var.b);
            zo zoVar = fi0Var.o;
            oa5 oa5Var = (oa5) trdVar.I.get(zoVar);
            mif.i(oa5Var, "Appropriate Api was not requested.");
            if (!oa5Var.q() && yrdVar.i.containsKey(zoVar)) {
                fi0Var.o(new Status(17, null, null, null));
                return fi0Var;
            }
            try {
                fi0Var.n(oa5Var);
            } catch (DeadObjectException e) {
                fi0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                fi0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return fi0Var;
        } catch (DeadObjectException unused) {
            jrd jrdVar = new jrd(this, this);
            rrd rrdVar = yrdVar.e;
            rrdVar.sendMessage(rrdVar.obtainMessage(1, jrdVar));
            return fi0Var;
        }
    }

    @Override // wrd
    public final void q(int i) {
        yrd yrdVar = this.a;
        yrdVar.h();
        yrdVar.p.g(i);
    }

    @Override // wrd
    public final void E() {
    }

    @Override // wrd
    public final void a() {
    }

    @Override // wrd
    public final void d(Bundle bundle) {
    }

    @Override // wrd
    public final void B(sw2 sw2Var, bp bpVar, boolean z) {
    }
}
