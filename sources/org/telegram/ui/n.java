package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ArticleViewer$WindowView b;

    public n(ArticleViewer$WindowView articleViewer$WindowView, boolean z) {
        this.b = articleViewer$WindowView;
        this.a = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArticleViewer$WindowView articleViewer$WindowView = this.b;
        o oVar = articleViewer$WindowView.I;
        boolean z = articleViewer$WindowView.e;
        boolean z2 = this.a;
        if (z) {
            Object obj = null;
            oVar.v0[0].setBackgroundDrawable(null);
            if (!z2) {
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
                obj = io4.l(1, oVar.e0);
                oVar.Q0.Q(oVar.v0[0].b);
                fwb fwbVar = oVar.Q0;
                fwbVar.z0 = oVar.v0[0].d;
                fwbVar.e(true);
                oVar.g0(false);
                oVar.d0();
            }
            oVar.v0[1].a();
            oVar.v0[1].setVisibility(8);
            if (obj instanceof ww) {
                ((ww) obj).a();
            }
            if (obj instanceof TLRPC.WebPage) {
                u8d.o((TLRPC.WebPage) obj);
            }
        } else if (!z2) {
            px pxVar2 = oVar.L;
            if (pxVar2 != null) {
                pxVar2.release();
                oVar.p();
            } else {
                oVar.S();
                oVar.K();
            }
        }
        articleViewer$WindowView.e = false;
        articleViewer$WindowView.d = false;
        oVar.V0 = false;
    }
}
