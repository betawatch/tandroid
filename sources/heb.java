// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class heb extends AnimatorListenerAdapter {
    public final /* synthetic */ ieb a;

    public heb(ieb iebVar) {
        this.a = iebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ieb iebVar = this.a;
        adb adbVar = iebVar.t0;
        iebVar.D0 = iebVar.C0;
        iebVar.d(iebVar.f0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = iebVar.e;
        int i = 2 - iebVar.C0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) iebVar.h0.f;
        djb.m1(iebVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - iebVar.C0].document, j38.p2);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) iebVar.i0.f;
        if (stargiftattributepattern != null) {
            rn l = rn.l(hwc.w0, 7, stargiftattributepattern.document);
            l.m = true;
            l.t();
        }
        cn.r(adbVar);
        cn.h3(adbVar, 2500L);
    }
}
