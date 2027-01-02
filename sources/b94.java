// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b94 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new b94());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        c94 c94Var = (c94) view;
        c94Var.a((vzc) zefVar.H, z, zefVar.u, false);
        c94Var.f.a(zefVar.u, false);
        c94Var.setAddOnClickListener(zefVar.E);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new c94(context, aveVar);
    }
}
