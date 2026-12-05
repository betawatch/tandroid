// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gs8 extends sd9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ hs8 d;

    public gs8(hs8 hs8Var, Context context) {
        this.d = hs8Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return !((js8) this.d.n.d.get(ue9Var.b())).a.current;
    }

    @Override // yd9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        us8 us8Var = (us8) ue9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        us8Var.a((js8) premiumPreviewFragment.d.get(i), i != b() - 1);
        us8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        fs8 fs8Var = new fs8(this, this.c);
        fs8Var.setCirclePaintProvider(new ue8((Object) this, (Object) fs8Var, (byte) 8));
        return new dd9(fs8Var);
    }
}
