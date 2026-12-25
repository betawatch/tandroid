package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ o b;

    /* JADX WARN: Multi-variable type inference failed */
    public c(o oVar, int i) {
        this.b = oVar;
        this.a = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.b;
        oVar.y0[1].a();
        oVar.y0[1].setVisibility(8);
        oVar.T0.Q(oVar.y0[0].b);
        f5c f5cVar = oVar.T0;
        m[] mVarArr = oVar.y0;
        f5cVar.z0 = mVarArr[0].d;
        boolean z = this.a;
        mVarArr[z ? 1 : 0].setBackgroundDrawable(null);
        oVar.y0[z ? 1 : 0].setLayerType(0, null);
        oVar.z0 = null;
        oVar.j0.f = false;
    }
}
