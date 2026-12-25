// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b85 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new b85());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        qka qkaVar = (qka) view;
        qr2 qr2Var = yrcVar.l;
        CharSequence charSequence = yrcVar.m;
        CharSequence charSequence2 = yrcVar.n;
        qkaVar.x.setVisibility(8);
        qkaVar.L = null;
        qkaVar.M = null;
        yg0 yg0Var = qkaVar.c;
        yg0Var.setRoundRadius(cn.M(20.0f));
        yg0Var.setImageDrawable(qr2Var);
        ai0 ai0Var = qkaVar.d;
        ai0Var.k(charSequence);
        boolean[] zArr = qkaVar.s;
        zArr[0] = false;
        qkaVar.setSubtitle(charSequence2);
        f8c.W(qkaVar.e, zArr[0] ? d7c.h5 : d7c.l5, qkaVar.a);
        dl2 dl2Var = qkaVar.w;
        if (dl2Var != null) {
            dl2Var.setAlpha(1.0f);
        }
        ai0Var.i(null);
        qkaVar.setDivider(z);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        qka qkaVar = new qka(context, false, false, z6cVar, false);
        qkaVar.setCellBackgroundVisible(false);
        return qkaVar;
    }
}
