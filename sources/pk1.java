// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pk1 extends to9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ h8c d;
    public final /* synthetic */ int e;
    public final /* synthetic */ rk1 f;

    public pk1(rk1 rk1Var, Activity activity, h8c h8cVar, int i) {
        this.f = rk1Var;
        this.c = activity;
        this.d = h8cVar;
        this.e = i;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        gq7 gq7Var = pq7.v1(this.e).K3;
        if (gq7Var == null) {
            return 0;
        }
        return gq7Var.c.size();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        qk1 qk1Var = (qk1) vp9Var.a;
        n9c.h(l8c.X5, this.d, qk1Var);
        boolean z = i == this.f.e;
        qk1Var.s = z;
        qk1Var.w.g(z, true);
        qk1Var.invalidate();
        gq7 gq7Var = pq7.v1(this.e).K3;
        if (gq7Var != null) {
            ArrayList arrayList = gq7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            qk1Var.a((fq7) arrayList.get(i));
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new eo9(new qk1(this.f, this.c));
    }
}
