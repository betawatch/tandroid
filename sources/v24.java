// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v24 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new v24());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        w24 w24Var = (w24) view;
        w24Var.n = (xjf) zefVar.H;
        w24Var.r = zefVar;
        w24Var.b(zefVar.A, false);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new w24(context, aveVar);
    }
}
