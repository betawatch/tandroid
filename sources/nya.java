// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nya extends AnimatorListenerAdapter {
    public final /* synthetic */ oya a;

    public nya(oya oyaVar) {
        this.a = oyaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        oya oyaVar = this.a;
        lqa lqaVar = oyaVar.p0;
        oyaVar.z0 = oyaVar.y0;
        oyaVar.d(oyaVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = oyaVar.e;
        int i = 2 - oyaVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) oyaVar.d0.f;
        h3b.d1(oyaVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - oyaVar.y0].document, lq7.p2);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) oyaVar.e0.f;
        if (stargiftattributepattern != null) {
            wl l = wl.l(wec.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        hl.r(lqaVar);
        hl.e3(lqaVar, 2500L);
    }
}
