// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hu1 extends ei2 {
    public final /* synthetic */ wx1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(wx1 wx1Var, Context context) {
        super(context);
        this.f = wx1Var;
    }

    @Override // ei2
    public final void a(boolean z) {
        wx1 wx1Var = this.f;
        wx1Var.L5();
        wx1Var.J5();
        wx1Var.M5();
        wx1Var.N5();
        bv1 bv1Var = wx1Var.ec;
        if (bv1Var != null) {
            bv1Var.setTranslationY(wx1Var.ba + getCurrentHeight());
        }
        if (!z) {
            wx1Var.T7();
        } else {
            wx1Var.la = true;
            wx1Var.ed();
        }
    }
}
