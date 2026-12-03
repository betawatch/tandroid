// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i05 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new i05());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        p8a p8aVar = (p8a) view;
        qo2 qo2Var = cecVar.l;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        p8aVar.x.setVisibility(8);
        p8aVar.I = null;
        p8aVar.J = null;
        bf0 bf0Var = p8aVar.c;
        bf0Var.setRoundRadius(pl.M(20.0f));
        bf0Var.setImageDrawable(qo2Var);
        dg0 dg0Var = p8aVar.d;
        dg0Var.k(charSequence);
        boolean[] zArr = p8aVar.s;
        zArr[0] = false;
        p8aVar.setSubtitle(charSequence2);
        uub.W(p8aVar.e, zArr[0] ? wtb.n5 : wtb.r5, p8aVar.a);
        ei2 ei2Var = p8aVar.w;
        if (ei2Var != null) {
            ei2Var.setAlpha(1.0f);
        }
        dg0Var.i(null);
        p8aVar.setDivider(z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        p8a p8aVar = new p8a(context, false, false, stbVar, false);
        p8aVar.setCellBackgroundVisible(false);
        return p8aVar;
    }
}
