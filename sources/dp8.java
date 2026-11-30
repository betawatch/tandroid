// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dp8 extends qa9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ep8 d;

    public dp8(ep8 ep8Var, Context context) {
        this.d = ep8Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return !((gp8) this.d.n.d.get(ub9Var.b())).a.current;
    }

    @Override // xa9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        rp8 rp8Var = (rp8) ub9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        rp8Var.a((gp8) premiumPreviewFragment.d.get(i), i != b() - 1);
        rp8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        cp8 cp8Var = new cp8(this, this.c);
        cp8Var.setCirclePaintProvider(new rb8((Object) this, (Object) cp8Var, (byte) 8));
        return new ba9(cp8Var);
    }
}
