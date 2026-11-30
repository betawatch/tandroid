// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qy4 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new qy4());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        w6a w6aVar = (w6a) view;
        jn2 jn2Var = accVar.l;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        w6aVar.x.setVisibility(8);
        w6aVar.I = null;
        w6aVar.J = null;
        de0 de0Var = w6aVar.c;
        de0Var.setRoundRadius(hl.M(20.0f));
        de0Var.setImageDrawable(jn2Var);
        ff0 ff0Var = w6aVar.d;
        ff0Var.k(charSequence);
        boolean[] zArr = w6aVar.s;
        zArr[0] = false;
        w6aVar.setSubtitle(charSequence2);
        vsb.W(w6aVar.e, zArr[0] ? xrb.n5 : xrb.r5, w6aVar.a);
        yg2 yg2Var = w6aVar.w;
        if (yg2Var != null) {
            yg2Var.setAlpha(1.0f);
        }
        ff0Var.i(null);
        w6aVar.setDivider(z);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        w6a w6aVar = new w6a(context, false, false, trbVar, false);
        w6aVar.setCellBackgroundVisible(false);
        return w6aVar;
    }
}
