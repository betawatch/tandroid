// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q4b extends AnimatorListenerAdapter {
    public final /* synthetic */ r4b a;

    public q4b(r4b r4bVar) {
        this.a = r4bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        r4b r4bVar = this.a;
        qwa qwaVar = r4bVar.t0;
        r4bVar.D0 = r4bVar.C0;
        r4bVar.d(r4bVar.f0);
        lsc[] lscVarArr = r4bVar.e;
        int i = 2 - r4bVar.C0;
        lscVarArr[i] = (lsc) r4bVar.h0.f;
        l9b.m1(r4bVar.d[i].getImageReceiver(), lscVarArr[2 - r4bVar.C0].document, ex7.p2);
        psc pscVar = (psc) r4bVar.i0.f;
        if (pscVar != null) {
            cn l = cn.l(t9f.w0, 7, pscVar.document);
            l.m = true;
            l.t();
        }
        nm.r(qwaVar);
        nm.i3(qwaVar, 2500L);
    }
}
