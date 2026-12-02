// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class iq8 extends tb9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ jq8 d;

    public iq8(jq8 jq8Var, Context context) {
        this.d = jq8Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return !((lq8) this.d.n.d.get(zc9Var.b())).a.current;
    }

    @Override // cc9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        wq8 wq8Var = (wq8) zc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        wq8Var.a((lq8) premiumPreviewFragment.d.get(i), i != b() - 1);
        wq8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        hq8 hq8Var = new hq8(this, this.c);
        hq8Var.setCirclePaintProvider(new wc8((Object) this, (Object) hq8Var, (byte) 8));
        return new eb9(hq8Var);
    }
}
