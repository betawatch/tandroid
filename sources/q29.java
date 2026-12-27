// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q29 extends no9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ r29 d;

    public q29(r29 r29Var, Context context) {
        this.d = r29Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return !((t29) this.d.n.d.get(pp9Var.b())).a.current;
    }

    @Override // to9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        e39 e39Var = (e39) pp9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        e39Var.a((t29) premiumPreviewFragment.d.get(i), i != b() - 1);
        e39Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        p29 p29Var = new p29(this, this.c);
        p29Var.setCirclePaintProvider(new il8((Object) this, (Object) p29Var, (byte) 13));
        return new yn9(p29Var);
    }
}
