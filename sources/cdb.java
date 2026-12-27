// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class cdb extends AnimatorListenerAdapter {
    public final /* synthetic */ ddb a;

    public cdb(ddb ddbVar) {
        this.a = ddbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ddb ddbVar = this.a;
        ubb ubbVar = ddbVar.t0;
        ddbVar.D0 = ddbVar.C0;
        ddbVar.d(ddbVar.f0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = ddbVar.e;
        int i = 2 - ddbVar.C0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) ddbVar.h0.f;
        xhb.m1(ddbVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - ddbVar.C0].document, q28.p2);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ddbVar.i0.f;
        if (stargiftattributepattern != null) {
            pn l = pn.l(aee.w0, 7, stargiftattributepattern.document);
            l.m = true;
            l.t();
        }
        an.r(ubbVar);
        an.i3(ubbVar, 2500L);
    }
}
