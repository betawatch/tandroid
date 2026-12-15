// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ou8 extends fg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ pu8 d;

    public ou8(pu8 pu8Var, Context context) {
        this.d = pu8Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return !((ru8) this.d.n.d.get(hh9Var.b())).a.current;
    }

    @Override // lg9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        dv8 dv8Var = (dv8) hh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        dv8Var.a((ru8) premiumPreviewFragment.d.get(i), i != b() - 1);
        dv8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        nu8 nu8Var = new nu8(this, this.c);
        nu8Var.setCirclePaintProvider(new se8((Object) this, (Object) nu8Var, (byte) 10));
        return new qf9(nu8Var);
    }
}
