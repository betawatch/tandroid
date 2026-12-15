// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class j4b extends AnimatorListenerAdapter {
    public final /* synthetic */ l4b a;

    public j4b(l4b l4bVar) {
        this.a = l4bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        l4b l4bVar = this.a;
        wea weaVar = l4bVar.q0;
        l4bVar.A0 = l4bVar.z0;
        l4bVar.d(l4bVar.c0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = l4bVar.e;
        int i = 2 - l4bVar.z0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) l4bVar.e0.f;
        g9b.f1(l4bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - l4bVar.z0].document, ov7.p2);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) l4bVar.f0.f;
        if (stargiftattributepattern != null) {
            qm l = qm.l(wkc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        bm.r(weaVar);
        bm.g3(weaVar, 2500L);
    }
}
