// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h19 extends an9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ i19 d;

    public h19(i19 i19Var, Context context) {
        this.d = i19Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return !((k19) this.d.n.d.get(co9Var.b())).a.current;
    }

    @Override // gn9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        v19 v19Var = (v19) co9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        v19Var.a((k19) premiumPreviewFragment.d.get(i), i != b() - 1);
        v19Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        g19 g19Var = new g19(this, this.c);
        g19Var.setCirclePaintProvider(new kk8((Object) this, (Object) g19Var, (byte) 11));
        return new lm9(g19Var);
    }
}
