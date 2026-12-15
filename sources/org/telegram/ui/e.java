package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e extends AnimatorListenerAdapter {
    public final /* synthetic */ o a;

    public e(o oVar) {
        this.a = oVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.a;
        if (oVar.g0.f) {
            oVar.v0[0].setBackgroundDrawable(null);
            m[] mVarArr = oVar.v0;
            m mVar = mVarArr[1];
            mVarArr[1] = mVarArr[0];
            mVarArr[0] = mVar;
            oVar.i0.i();
            oVar.b1.a(oVar.v0[0].getBackgroundColor(), true);
            oVar.c1.a(oVar.v0[1].getBackgroundColor(), true);
            px pxVar = oVar.L;
            if (pxVar != null) {
                pxVar.z();
            }
            Object l = jo4.l(1, oVar.e0);
            oVar.Q0.Q(oVar.v0[0].b);
            hwb hwbVar = oVar.Q0;
            hwbVar.z0 = oVar.v0[0].d;
            hwbVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.v0[1].a();
            oVar.v0[1].setVisibility(8);
            if (l instanceof ww) {
                ((ww) l).a();
            }
            if (l instanceof TLRPC.WebPage) {
                w8d.o((TLRPC.WebPage) l);
            }
        } else {
            oVar.S();
            oVar.K();
        }
        ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
        articleViewer$WindowView.f = false;
        articleViewer$WindowView.d = false;
        oVar.V0 = false;
    }
}
