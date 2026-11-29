package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ o a;

    public f(o oVar) {
        this.a = oVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.a;
        ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
        sx sxVar = oVar.L;
        if (articleViewer$WindowView.e) {
            oVar.v0[0].setBackgroundDrawable(null);
            m[] mVarArr = oVar.v0;
            m mVar = mVarArr[1];
            mVarArr[1] = mVarArr[0];
            mVarArr[0] = mVar;
            oVar.i0.i();
            oVar.b1.a(oVar.v0[0].getBackgroundColor(), true);
            oVar.c1.a(oVar.v0[1].getBackgroundColor(), true);
            if (sxVar != null) {
                sxVar.z();
            }
            Object l = te4.l(1, oVar.e0);
            oVar.Q0.Q(oVar.v0[0].b);
            cpb cpbVar = oVar.Q0;
            cpbVar.z0 = oVar.v0[0].d;
            cpbVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.v0[1].a();
            oVar.v0[1].setVisibility(8);
            if (l instanceof zw) {
                ((zw) l).a();
            }
            if (l instanceof TLRPC.WebPage) {
                z0d.o((TLRPC.WebPage) l);
            }
        } else if (sxVar != null) {
            sxVar.release();
            oVar.p();
        } else {
            oVar.S();
            oVar.K();
        }
        ArticleViewer$WindowView articleViewer$WindowView2 = oVar.g0;
        articleViewer$WindowView2.e = false;
        articleViewer$WindowView2.d = false;
        oVar.V0 = false;
    }
}
