// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nk1 extends tn9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ z6c d;
    public final /* synthetic */ int e;
    public final /* synthetic */ pk1 f;

    public nk1(pk1 pk1Var, Activity activity, z6c z6cVar, int i) {
        this.f = pk1Var;
        this.c = activity;
        this.d = z6cVar;
        this.e = i;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override // zn9
    public final int b() {
        tp7 tp7Var = cq7.w1(this.e).K3;
        if (tp7Var == null) {
            return 0;
        }
        return tp7Var.c.size();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        ok1 ok1Var = (ok1) vo9Var.a;
        f8c.h(d7c.X5, this.d, ok1Var);
        boolean z = i == this.f.e;
        ok1Var.s = z;
        ok1Var.w.g(z, true);
        ok1Var.invalidate();
        tp7 tp7Var = cq7.w1(this.e).K3;
        if (tp7Var != null) {
            ArrayList arrayList = tp7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            ok1Var.a((sp7) arrayList.get(i));
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new en9(new ok1(this.f, this.c));
    }
}
