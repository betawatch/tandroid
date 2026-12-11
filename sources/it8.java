// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class it8 extends xe9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ jt8 d;

    public it8(jt8 jt8Var, Context context) {
        this.d = jt8Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return !((lt8) this.d.n.d.get(zf9Var.b())).a.current;
    }

    @Override // df9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        xt8 xt8Var = (xt8) zf9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        xt8Var.a((lt8) premiumPreviewFragment.d.get(i), i != b() - 1);
        xt8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ht8 ht8Var = new ht8(this, this.c);
        ht8Var.setCirclePaintProvider(new ld8((Object) this, (Object) ht8Var, (byte) 9));
        return new ie9(ht8Var);
    }
}
