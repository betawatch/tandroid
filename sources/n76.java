// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n76 implements te, hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z76 b;

    public /* synthetic */ n76(z76 z76Var, byte b) {
        this.a = b;
        this.b = z76Var;
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        z76 z76Var = this.b;
        z76Var.m1.getOnItemClickListener().f(i, view);
        if (z76Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                z76Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                z76Var.dismiss();
                bfVar.dismiss();
                break;
            default:
                bfVar.dismiss();
                z76Var.V0();
                break;
        }
    }
}
