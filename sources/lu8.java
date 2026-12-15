// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lu8 extends cg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ mu8 d;

    public lu8(mu8 mu8Var, Context context) {
        this.d = mu8Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return !((ou8) this.d.n.d.get(eh9Var.b())).a.current;
    }

    @Override // ig9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        av8 av8Var = (av8) eh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        av8Var.a((ou8) premiumPreviewFragment.d.get(i), i != b() - 1);
        av8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        ku8 ku8Var = new ku8(this, this.c);
        ku8Var.setCirclePaintProvider(new pe8((Object) this, (Object) ku8Var, (byte) 10));
        return new nf9(ku8Var);
    }
}
