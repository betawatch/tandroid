// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ns8 extends be9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ os8 d;

    public ns8(os8 os8Var, Context context) {
        this.d = os8Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return !((qs8) this.d.n.d.get(ef9Var.b())).a.current;
    }

    @Override // ie9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        bt8 bt8Var = (bt8) ef9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        bt8Var.a((qs8) premiumPreviewFragment.d.get(i), i != b() - 1);
        bt8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        ms8 ms8Var = new ms8(this, this.c);
        ms8Var.setCirclePaintProvider(new bf8((Object) this, (Object) ms8Var, (byte) 8));
        return new md9(ms8Var);
    }
}
