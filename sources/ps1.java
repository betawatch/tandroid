// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ps1 extends of2 {
    public final /* synthetic */ yv1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(yv1 yv1Var, Context context) {
        super(context);
        this.f = yv1Var;
    }

    @Override // of2
    public final void a(boolean z) {
        yv1 yv1Var = this.f;
        yv1Var.M5();
        yv1Var.K5();
        yv1Var.N5();
        yv1Var.O5();
        it1 it1Var = yv1Var.fc;
        if (it1Var != null) {
            it1Var.setTranslationY(yv1Var.ca + getCurrentHeight());
        }
        if (!z) {
            yv1Var.W7();
        } else {
            yv1Var.ma = true;
            yv1Var.hd();
        }
    }
}
