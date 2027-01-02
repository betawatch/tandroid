// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class pf9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new pf9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        qf9 qf9Var = (qf9) view;
        em0 em0Var = (em0) zefVar.H;
        hi9 hi9Var = (hi9) zefVar.I;
        qf9Var.a = em0Var;
        qf9Var.I = hi9Var;
        qf9Var.c(em0Var);
        qf9Var.j();
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        qf9 qf9Var = new qf9(i, aveVar, context);
        qf9Var.setBackground(new zg9(eve.u0(eve.X5, aveVar)));
        return qf9Var;
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
