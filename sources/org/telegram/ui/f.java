package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ o a;

    public f(o oVar) {
        this.a = oVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.a;
        ArticleViewer$WindowView articleViewer$WindowView = oVar.j0;
        rx rxVar = oVar.O;
        if (articleViewer$WindowView.e) {
            oVar.y0[0].setBackgroundDrawable(null);
            m[] mVarArr = oVar.y0;
            m mVar = mVarArr[1];
            mVarArr[1] = mVarArr[0];
            mVarArr[0] = mVar;
            oVar.l0.i();
            oVar.e1.a(oVar.y0[0].getBackgroundColor(), true);
            oVar.f1.a(oVar.y0[1].getBackgroundColor(), true);
            if (rxVar != null) {
                rxVar.z();
            }
            Object n = nk4.n(1, oVar.h0);
            oVar.T0.Q(oVar.y0[0].b);
            k4c k4cVar = oVar.T0;
            k4cVar.z0 = oVar.y0[0].d;
            k4cVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.y0[1].a();
            oVar.y0[1].setVisibility(8);
            if (n instanceof yw) {
                ((yw) n).a();
            }
            if (n instanceof TLRPC.WebPage) {
                fjd.o((TLRPC.WebPage) n);
            }
        } else if (rxVar != null) {
            rxVar.release();
            oVar.p();
        } else {
            oVar.S();
            oVar.K();
        }
        ArticleViewer$WindowView articleViewer$WindowView2 = oVar.j0;
        articleViewer$WindowView2.e = false;
        articleViewer$WindowView2.d = false;
        oVar.Y0 = false;
    }
}
