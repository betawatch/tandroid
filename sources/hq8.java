// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hq8 extends sb9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ iq8 d;

    public hq8(iq8 iq8Var, Context context) {
        this.d = iq8Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return !((kq8) this.d.n.d.get(yc9Var.b())).a.current;
    }

    @Override // bc9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        vq8 vq8Var = (vq8) yc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        vq8Var.a((kq8) premiumPreviewFragment.d.get(i), i != b() - 1);
        vq8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        gq8 gq8Var = new gq8(this, this.c);
        gq8Var.setCirclePaintProvider(new vc8((Object) this, (Object) gq8Var, (byte) 8));
        return new db9(gq8Var);
    }
}
