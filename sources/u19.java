// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u19 extends tn9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ v19 d;

    public u19(v19 v19Var, Context context) {
        this.d = v19Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return !((x19) this.d.n.d.get(vo9Var.b())).a.current;
    }

    @Override // zn9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        i29 i29Var = (i29) vo9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        i29Var.a((x19) premiumPreviewFragment.d.get(i), i != b() - 1);
        i29Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        t19 t19Var = new t19(this, this.c);
        t19Var.setCirclePaintProvider(new nk8((Object) this, (Object) t19Var, (byte) 12));
        return new en9(t19Var);
    }
}
