// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class teg implements ffg {
    public final hfg a;

    public teg(hfg hfgVar) {
        this.a = hfgVar;
    }

    @Override // ffg
    public final ci0 b(ci0 ci0Var) {
        hfg hfgVar = this.a;
        try {
            cfg cfgVar = hfgVar.o;
            xy6 xy6Var = cfgVar.Q;
            ((Set) xy6Var.b).add(ci0Var);
            ci0Var.g.set((agg) xy6Var.c);
            mp mpVar = ci0Var.o;
            a35 a35Var = (a35) cfgVar.I.get(mpVar);
            c7i.i(a35Var, "Appropriate Api was not requested.");
            if (!a35Var.q() && hfgVar.i.containsKey(mpVar)) {
                ci0Var.o(new Status(17, null, null, null));
                return ci0Var;
            }
            try {
                ci0Var.n(a35Var);
            } catch (DeadObjectException e) {
                ci0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                ci0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return ci0Var;
        } catch (DeadObjectException unused) {
            seg segVar = new seg(this, this);
            afg afgVar = hfgVar.e;
            afgVar.sendMessage(afgVar.obtainMessage(1, segVar));
            return ci0Var;
        }
    }

    @Override // ffg
    public final void q(int i) {
        hfg hfgVar = this.a;
        hfgVar.h();
        hfgVar.p.p(i);
    }

    @Override // ffg
    public final boolean t() {
        hfg hfgVar = this.a;
        hfgVar.o.getClass();
        hfgVar.h();
        return true;
    }

    @Override // ffg
    public final void a() {
    }

    @Override // ffg
    public final void y() {
    }

    @Override // ffg
    public final void d(Bundle bundle) {
    }

    @Override // ffg
    public final void v(ks2 ks2Var, op opVar, boolean z) {
    }
}
