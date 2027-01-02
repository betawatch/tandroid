// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kz4 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new kz4());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        p2a p2aVar = (p2a) view;
        mm2 mm2Var = zefVar.l;
        CharSequence charSequence = zefVar.m;
        CharSequence charSequence2 = zefVar.n;
        p2aVar.x.setVisibility(8);
        p2aVar.L = null;
        p2aVar.M = null;
        vf0 vf0Var = p2aVar.c;
        vf0Var.setRoundRadius(pm.M(20.0f));
        vf0Var.setImageDrawable(mm2Var);
        xg0 xg0Var = p2aVar.d;
        xg0Var.k(charSequence);
        boolean[] zArr = p2aVar.s;
        zArr[0] = false;
        p2aVar.setSubtitle(charSequence2);
        fwe.W(p2aVar.e, zArr[0] ? eve.h5 : eve.l5, p2aVar.a);
        cg2 cg2Var = p2aVar.w;
        if (cg2Var != null) {
            cg2Var.setAlpha(1.0f);
        }
        xg0Var.i(null);
        p2aVar.setDivider(z);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        p2a p2aVar = new p2a(context, false, false, aveVar, false);
        p2aVar.setCellBackgroundVisible(false);
        return p2aVar;
    }
}
