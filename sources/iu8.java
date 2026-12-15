// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class iu8 extends zf9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ju8 d;

    public iu8(ju8 ju8Var, Context context) {
        this.d = ju8Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return !((lu8) this.d.n.d.get(bh9Var.b())).a.current;
    }

    @Override // fg9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        xu8 xu8Var = (xu8) bh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        xu8Var.a((lu8) premiumPreviewFragment.d.get(i), i != b() - 1);
        xu8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        hu8 hu8Var = new hu8(this, this.c);
        hu8Var.setCirclePaintProvider(new me8((Object) this, (Object) hu8Var, (byte) 10));
        return new kf9(hu8Var);
    }
}
