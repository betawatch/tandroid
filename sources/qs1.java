// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qs1 extends of2 {
    public final /* synthetic */ gw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs1(gw1 gw1Var, Context context) {
        super(context);
        this.f = gw1Var;
    }

    @Override // of2
    public final void a(boolean z) {
        gw1 gw1Var = this.f;
        gw1Var.F5();
        gw1Var.D5();
        gw1Var.G5();
        gw1Var.H5();
        mt1 mt1Var = gw1Var.Vb;
        if (mt1Var != null) {
            mt1Var.setTranslationY(gw1Var.V9 + getCurrentHeight());
        }
        if (!z) {
            gw1Var.N7();
        } else {
            gw1Var.ca = true;
            gw1Var.Sc();
        }
    }
}
