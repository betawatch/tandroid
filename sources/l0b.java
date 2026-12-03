// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class l0b extends AnimatorListenerAdapter {
    public final /* synthetic */ m0b a;

    public l0b(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m0b m0bVar = this.a;
        doa doaVar = m0bVar.p0;
        m0bVar.z0 = m0bVar.y0;
        m0bVar.d(m0bVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = m0bVar.e;
        int i = 2 - m0bVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) m0bVar.d0.f;
        f5b.e1(m0bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - m0bVar.y0].document, es7.p2);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) m0bVar.e0.f;
        if (stargiftattributepattern != null) {
            em l = em.l(ygc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        pl.r(doaVar);
        pl.f3(doaVar, 2500L);
    }
}
