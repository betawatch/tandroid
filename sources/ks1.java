// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ks1 extends jf2 {
    public final /* synthetic */ bw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks1(bw1 bw1Var, Context context) {
        super(context);
        this.f = bw1Var;
    }

    @Override // jf2
    public final void a(boolean z) {
        bw1 bw1Var = this.f;
        bw1Var.F5();
        bw1Var.D5();
        bw1Var.G5();
        bw1Var.H5();
        ht1 ht1Var = bw1Var.Vb;
        if (ht1Var != null) {
            ht1Var.setTranslationY(bw1Var.V9 + getCurrentHeight());
        }
        if (!z) {
            bw1Var.N7();
        } else {
            bw1Var.ca = true;
            bw1Var.Rc();
        }
    }
}
