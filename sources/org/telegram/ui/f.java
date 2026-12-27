package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        qy qyVar = oVar.O;
        if (articleViewer$WindowView.e) {
            oVar.y0[0].setBackgroundDrawable(null);
            m[] mVarArr = oVar.y0;
            m mVar = mVarArr[1];
            mVarArr[1] = mVarArr[0];
            mVarArr[0] = mVar;
            oVar.l0.i();
            oVar.e1.a(oVar.y0[0].getBackgroundColor(), true);
            oVar.f1.a(oVar.y0[1].getBackgroundColor(), true);
            if (qyVar != null) {
                qyVar.z();
            }
            Object n = jl4.n(1, oVar.h0);
            oVar.T0.Q(oVar.y0[0].b);
            hod hodVar = oVar.T0;
            hodVar.z0 = oVar.y0[0].d;
            hodVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.y0[1].a();
            oVar.y0[1].setVisibility(8);
            if (n instanceof wx) {
                ((wx) n).a();
            }
            if (n instanceof TLRPC.WebPage) {
                k3f.o((TLRPC.WebPage) n);
            }
        } else if (qyVar != null) {
            qyVar.release();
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
