// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class do8 extends t99 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ eo8 d;

    public do8(eo8 eo8Var, Context context) {
        this.d = eo8Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return !((go8) this.d.n.d.get(xa9Var.b())).a.current;
    }

    @Override // aa9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        ro8 ro8Var = (ro8) xa9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        ro8Var.a((go8) premiumPreviewFragment.d.get(i), i != b() - 1);
        ro8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        co8 co8Var = new co8(this, this.c);
        co8Var.setCirclePaintProvider(new va8((Object) this, (Object) co8Var, (byte) 8));
        return new e99(co8Var);
    }
}
