// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class h05 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new h05());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        p8a p8aVar = (p8a) view;
        po2 po2Var = cecVar.l;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        p8aVar.x.setVisibility(8);
        p8aVar.I = null;
        p8aVar.J = null;
        af0 af0Var = p8aVar.c;
        af0Var.setRoundRadius(ol.M(20.0f));
        af0Var.setImageDrawable(po2Var);
        cg0 cg0Var = p8aVar.d;
        cg0Var.k(charSequence);
        boolean[] zArr = p8aVar.s;
        zArr[0] = false;
        p8aVar.setSubtitle(charSequence2);
        vub.W(p8aVar.e, zArr[0] ? xtb.n5 : xtb.r5, p8aVar.a);
        di2 di2Var = p8aVar.w;
        if (di2Var != null) {
            di2Var.setAlpha(1.0f);
        }
        cg0Var.i(null);
        p8aVar.setDivider(z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        p8a p8aVar = new p8a(context, false, false, stbVar, false);
        p8aVar.setCellBackgroundVisible(false);
        return p8aVar;
    }
}
