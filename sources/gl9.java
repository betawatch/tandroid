// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class gl9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new gl9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        qrc qrcVar;
        hl9 hl9Var = (hl9) view;
        em0 em0Var = (em0) zefVar.H;
        xh9 xh9Var = (xh9) zefVar.I;
        kg9 kg9Var = hl9Var.r;
        hl9Var.a = em0Var;
        hl9Var.s = xh9Var;
        hl9Var.g(pm.M(16.0f), pm.M(1.0f), pm.M(16.0f), pm.M(8.0f));
        hl9Var.c(em0Var);
        if (xh9Var != null) {
            qrcVar = (qrc) xh9Var.a.x3.get(Long.valueOf(em0Var.t));
        } else {
            qrcVar = null;
        }
        if (String.valueOf(kg9Var.getText()).equals(gqg.l(qrcVar))) {
            return;
        }
        kg9Var.setTextSilently(lw3.m(gqg.r(qrcVar, null, true), kg9Var.getPaint().getFontMetricsInt(), false, null, 0));
        kg9Var.f();
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new hl9(context, aveVar);
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
