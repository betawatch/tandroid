// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c3b extends AnimatorListenerAdapter {
    public final /* synthetic */ d3b a;

    public c3b(d3b d3bVar) {
        this.a = d3bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d3b d3bVar = this.a;
        jea jeaVar = d3bVar.q0;
        d3bVar.A0 = d3bVar.z0;
        d3bVar.d(d3bVar.c0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = d3bVar.e;
        int i = 2 - d3bVar.z0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) d3bVar.e0.f;
        y7b.e1(d3bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - d3bVar.z0].document, dv7.p2);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) d3bVar.f0.f;
        if (stargiftattributepattern != null) {
            qm l = qm.l(njc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        bm.r(jeaVar);
        bm.g3(jeaVar, 2500L);
    }
}
