// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class bl2 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new bl2());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        view.requestLayout();
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        cl2 cl2Var = new cl2(context, aveVar, (byte) 0);
        cl2Var.setIsSingleCell(true);
        cl2Var.setViewType(35);
        return cl2Var;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
