// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q19 extends on9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ r19 d;

    public q19(r19 r19Var, Context context) {
        this.d = r19Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return !((t19) this.d.n.d.get(qo9Var.b())).a.current;
    }

    @Override // un9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        e29 e29Var = (e29) qo9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        e29Var.a((t19) premiumPreviewFragment.d.get(i), i != b() - 1);
        e29Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        p19 p19Var = new p19(this, this.c);
        p19Var.setCirclePaintProvider(new hk8((Object) this, (Object) p19Var, (byte) 13));
        return new zm9(p19Var);
    }
}
