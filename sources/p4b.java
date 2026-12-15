// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class p4b extends AnimatorListenerAdapter {
    public final /* synthetic */ r4b a;

    public p4b(r4b r4bVar) {
        this.a = r4bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        r4b r4bVar = this.a;
        bfa bfaVar = r4bVar.q0;
        r4bVar.A0 = r4bVar.z0;
        r4bVar.d(r4bVar.c0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = r4bVar.e;
        int i = 2 - r4bVar.z0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) r4bVar.e0.f;
        m9b.f1(r4bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - r4bVar.z0].document, uv7.p2);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) r4bVar.f0.f;
        if (stargiftattributepattern != null) {
            qm l = qm.l(ilc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        bm.r(bfaVar);
        bm.g3(bfaVar, 2500L);
    }
}
