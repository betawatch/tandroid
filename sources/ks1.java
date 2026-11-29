// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ks1 extends ze2 {
    public final /* synthetic */ zv1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks1(zv1 zv1Var, Context context) {
        super(context);
        this.f = zv1Var;
    }

    @Override // ze2
    public final void a(boolean z) {
        zv1 zv1Var = this.f;
        zv1Var.F5();
        zv1Var.D5();
        zv1Var.G5();
        zv1Var.H5();
        gt1 gt1Var = zv1Var.Nb;
        if (gt1Var != null) {
            gt1Var.setTranslationY(zv1Var.U9 + getCurrentHeight());
        }
        if (!z) {
            zv1Var.O7();
        } else {
            zv1Var.ba = true;
            zv1Var.Sc();
        }
    }
}
