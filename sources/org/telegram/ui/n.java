package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                rw rwVar = oVar.L;
                if (rwVar != null) {
                    rwVar.z();
                }
                obj = nf4.m(1, oVar.e0);
                oVar.Q0.Q(oVar.v0[0].b);
                grb grbVar = oVar.Q0;
                grbVar.z0 = oVar.v0[0].d;
                grbVar.e(true);
                oVar.g0(false);
                oVar.d0();
            }
            oVar.v0[1].a();
            oVar.v0[1].setVisibility(8);
            if (obj instanceof yv) {
                ((yv) obj).a();
            }
            if (obj instanceof TLRPC.WebPage) {
                k3d.o((TLRPC.WebPage) obj);
            }
        } else if (!z2) {
            rw rwVar2 = oVar.L;
            if (rwVar2 != null) {
                rwVar2.release();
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
