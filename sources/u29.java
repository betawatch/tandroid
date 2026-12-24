// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u29 extends to9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ v29 d;

    public u29(v29 v29Var, Context context) {
        this.d = v29Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return !((x29) this.d.n.d.get(vp9Var.b())).a.current;
    }

    @Override // zo9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        i39 i39Var = (i39) vp9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        i39Var.a((x29) premiumPreviewFragment.d.get(i), i != b() - 1);
        i39Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        t29 t29Var = new t29(this, this.c);
        t29Var.setCirclePaintProvider(new ol8((Object) this, (Object) t29Var, (byte) 12));
        return new eo9(t29Var);
    }
}
