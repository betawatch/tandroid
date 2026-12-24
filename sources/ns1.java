// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ns1 extends ag2 {
    public final /* synthetic */ zv1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns1(zv1 zv1Var, Context context) {
        super(context);
        this.f = zv1Var;
    }

    @Override // ag2
    public final void a(boolean z) {
        zv1 zv1Var = this.f;
        zv1Var.E5();
        zv1Var.C5();
        zv1Var.F5();
        zv1Var.G5();
        gt1 gt1Var = zv1Var.bc;
        if (gt1Var != null) {
            gt1Var.setTranslationY(zv1Var.X9 + getCurrentHeight());
        }
        if (!z) {
            zv1Var.L7();
        } else {
            zv1Var.ha = true;
            zv1Var.Uc();
        }
    }
}
