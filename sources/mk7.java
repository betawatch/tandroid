// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class mk7 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new mk7());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        nk7 nk7Var = (nk7) view;
        nk7Var.a(zefVar.d, zefVar.A, (s5b) zefVar.H);
        nk7Var.b(zefVar.e, false);
        boolean z2 = zefVar.f;
        if (nk7Var.h != z2) {
            nk7Var.h = z2;
            nk7Var.J.a(z2);
            nk7Var.invalidate();
        }
        nk7Var.setOnCheckboxClick(zefVar.E);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new nk7(context, aveVar);
    }
}
