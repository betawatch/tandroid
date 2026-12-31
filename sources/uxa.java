// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class uxa extends AnimatorListenerAdapter {
    public final /* synthetic */ vxa a;

    public uxa(vxa vxaVar) {
        this.a = vxaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vxa vxaVar = this.a;
        jva jvaVar = vxaVar.t0;
        vxaVar.D0 = vxaVar.C0;
        vxaVar.d(vxaVar.f0);
        vwc[] vwcVarArr = vxaVar.e;
        int i = 2 - vxaVar.C0;
        vwcVarArr[i] = (vwc) vxaVar.h0.f;
        n2b.n1(vxaVar.d[i].getImageReceiver(), vwcVarArr[2 - vxaVar.C0].document, ws7.p2);
        zwc zwcVar = (zwc) vxaVar.i0.f;
        if (zwcVar != null) {
            en l = en.l(zhf.w0, 7, zwcVar.document);
            l.m = true;
            l.t();
        }
        pm.r(jvaVar);
        pm.i3(jvaVar, 2500L);
    }
}
