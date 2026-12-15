// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mu8 extends dg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ nu8 d;

    public mu8(nu8 nu8Var, Context context) {
        this.d = nu8Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return !((pu8) this.d.n.d.get(fh9Var.b())).a.current;
    }

    @Override // jg9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        bv8 bv8Var = (bv8) fh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        bv8Var.a((pu8) premiumPreviewFragment.d.get(i), i != b() - 1);
        bv8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        lu8 lu8Var = new lu8(this, this.c);
        lu8Var.setCirclePaintProvider(new qe8((Object) this, (Object) lu8Var, (byte) 10));
        return new of9(lu8Var);
    }
}
