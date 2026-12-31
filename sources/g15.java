// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g15 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new g15());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        b7a b7aVar = (b7a) view;
        in2 in2Var = affVar.l;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        b7aVar.x.setVisibility(8);
        b7aVar.L = null;
        b7aVar.M = null;
        wf0 wf0Var = b7aVar.c;
        wf0Var.setRoundRadius(pm.M(20.0f));
        wf0Var.setImageDrawable(in2Var);
        yg0 yg0Var = b7aVar.d;
        yg0Var.k(charSequence);
        boolean[] zArr = b7aVar.s;
        zArr[0] = false;
        b7aVar.setSubtitle(charSequence2);
        bwe.W(b7aVar.e, zArr[0] ? ave.h5 : ave.l5, b7aVar.a);
        xg2 xg2Var = b7aVar.w;
        if (xg2Var != null) {
            xg2Var.setAlpha(1.0f);
        }
        yg0Var.i(null);
        b7aVar.setDivider(z);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        b7a b7aVar = new b7a(context, false, false, wueVar, false);
        b7aVar.setCellBackgroundVisible(false);
        return b7aVar;
    }
}
