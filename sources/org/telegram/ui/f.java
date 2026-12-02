package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        ex exVar = oVar.L;
        if (articleViewer$WindowView.e) {
            oVar.v0[0].setBackgroundDrawable(null);
            m[] mVarArr = oVar.v0;
            m mVar = mVarArr[1];
            mVarArr[1] = mVarArr[0];
            mVarArr[0] = mVar;
            oVar.i0.i();
            oVar.b1.a(oVar.v0[0].getBackgroundColor(), true);
            oVar.c1.a(oVar.v0[1].getBackgroundColor(), true);
            if (exVar != null) {
                exVar.z();
            }
            Object l = jg4.l(1, oVar.e0);
            oVar.Q0.Q(oVar.v0[0].b);
            zrb zrbVar = oVar.Q0;
            zrbVar.z0 = oVar.v0[0].d;
            zrbVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.v0[1].a();
            oVar.v0[1].setVisibility(8);
            if (l instanceof lw) {
                ((lw) l).a();
            }
            if (l instanceof TLRPC.WebPage) {
                j4d.o((TLRPC.WebPage) l);
            }
        } else if (exVar != null) {
            exVar.release();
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
