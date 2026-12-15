// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class m4b extends AnimatorListenerAdapter {
    public final /* synthetic */ o4b a;

    public m4b(o4b o4bVar) {
        this.a = o4bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o4b o4bVar = this.a;
        zea zeaVar = o4bVar.q0;
        o4bVar.A0 = o4bVar.z0;
        o4bVar.d(o4bVar.c0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = o4bVar.e;
        int i = 2 - o4bVar.z0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) o4bVar.e0.f;
        j9b.f1(o4bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - o4bVar.z0].document, rv7.p2);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) o4bVar.f0.f;
        if (stargiftattributepattern != null) {
            qm l = qm.l(dlc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        bm.r(zeaVar);
        bm.g3(zeaVar, 2500L);
    }
}
