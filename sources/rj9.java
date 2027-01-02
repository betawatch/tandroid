// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rj9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new rj9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        sj9 sj9Var = (sj9) view;
        sj9Var.set((prc) zefVar.H);
        sj9Var.setTranslationLoading(zefVar.e);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d && zefVar.H == zefVar2.H && zefVar.e == zefVar2.e;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        sj9 sj9Var = new sj9(i, aveVar, context);
        sj9Var.setPadding(pm.M(20.0f), 0, pm.M(20.0f), pm.M(16.0f));
        return sj9Var;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }
}
