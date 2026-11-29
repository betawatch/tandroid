// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nxa extends AnimatorListenerAdapter {
    public final /* synthetic */ oxa a;

    public nxa(oxa oxaVar) {
        this.a = oxaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        oxa oxaVar = this.a;
        mma mmaVar = oxaVar.p0;
        oxaVar.z0 = oxaVar.y0;
        oxaVar.d(oxaVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = oxaVar.e;
        int i = 2 - oxaVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) oxaVar.d0.f;
        h2b.e1(oxaVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - oxaVar.y0].document, op7.p2);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) oxaVar.e0.f;
        if (stargiftattributepattern != null) {
            wm l = wm.l(aec.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        hm.r(mmaVar);
        hm.d3(mmaVar, 2500L);
    }
}
