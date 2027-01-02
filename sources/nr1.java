// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nr1 extends kd2 {
    public final /* synthetic */ ku1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr1(ku1 ku1Var, Context context) {
        super(context);
        this.f = ku1Var;
    }

    @Override // kd2
    public final void a(boolean z) {
        ku1 ku1Var = this.f;
        ku1Var.M5();
        ku1Var.K5();
        ku1Var.N5();
        ku1Var.O5();
        es1 es1Var = ku1Var.fc;
        if (es1Var != null) {
            es1Var.setTranslationY(ku1Var.ca + getCurrentHeight());
        }
        if (!z) {
            ku1Var.W7();
        } else {
            ku1Var.ma = true;
            ku1Var.jd();
        }
    }
}
