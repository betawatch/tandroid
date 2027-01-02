// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class cg9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new cg9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        dg9 dg9Var = (dg9) view;
        em0 em0Var = (em0) zefVar.H;
        qh9 qh9Var = (qh9) zefVar.I;
        dg9Var.a = em0Var;
        dg9Var.w = qh9Var;
        dg9Var.x = md6.a0;
        dg9Var.c(em0Var);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new dg9(context, aveVar);
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
