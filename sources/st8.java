// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class st8 extends gf9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ tt8 d;

    public st8(tt8 tt8Var, Context context) {
        this.d = tt8Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return !((vt8) this.d.n.d.get(ig9Var.b())).a.current;
    }

    @Override // mf9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        hu8 hu8Var = (hu8) ig9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        hu8Var.a((vt8) premiumPreviewFragment.d.get(i), i != b() - 1);
        hu8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        rt8 rt8Var = new rt8(this, this.c);
        rt8Var.setCirclePaintProvider(new gg8((Object) this, (Object) rt8Var, (byte) 8));
        return new re9(rt8Var);
    }
}
