// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gw8 extends ai9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ hw8 d;

    public gw8(hw8 hw8Var, Context context) {
        this.d = hw8Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return !((jw8) this.d.n.d.get(cj9Var.b())).a.current;
    }

    @Override // gi9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        uw8 uw8Var = (uw8) cj9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        uw8Var.a((jw8) premiumPreviewFragment.d.get(i), i != b() - 1);
        uw8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        fw8 fw8Var = new fw8(this, this.c);
        fw8Var.setCirclePaintProvider(new if8((Object) this, (Object) fw8Var, (byte) 11));
        return new lh9(fw8Var);
    }
}
