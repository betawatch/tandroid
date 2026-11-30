// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fxa extends AnimatorListenerAdapter {
    public final /* synthetic */ gxa a;

    public fxa(gxa gxaVar) {
        this.a = gxaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        gxa gxaVar = this.a;
        epa epaVar = gxaVar.p0;
        gxaVar.z0 = gxaVar.y0;
        gxaVar.d(gxaVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = gxaVar.e;
        int i = 2 - gxaVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) gxaVar.d0.f;
        b2b.d1(gxaVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - gxaVar.y0].document, ep7.p2);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) gxaVar.e0.f;
        if (stargiftattributepattern != null) {
            vl l = vl.l(pdc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        gl.r(epaVar);
        gl.e3(epaVar, 2500L);
    }
}
