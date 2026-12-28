// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx5 implements ubf {
    public final /* synthetic */ s a;

    public /* synthetic */ lx5(s sVar) {
        this.a = sVar;
    }

    public final void a(float f) {
        hx9 hx9Var;
        s sVar = this.a;
        if (sVar.V == null || (hx9Var = sVar.b0) == null) {
            return;
        }
        float max = Math.max(1.01f, Math.min(10.0f, hx9Var.d));
        ValueAnimator valueAnimator = sVar.e2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        vbf vbfVar = sVar.c2;
        if (vbfVar != null && vbfVar.K && vbfVar.L) {
            float max2 = Math.max(1.0f, Math.min(max, f));
            sVar.d2 = max2;
            float f2 = (max2 - 1.0f) / (max - 1.0f);
            sVar.D0 = f2;
            sVar.V.G(f2);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat((float) Math.log(sVar.d2), (float) Math.log(Math.max(1.0f, Math.min(max, f))));
        sVar.e2 = ofFloat;
        ofFloat.addUpdateListener(new ao1(sVar, max, (byte) 6));
        sVar.e2.setDuration(260L);
        sVar.e2.addListener(new px5(sVar, (byte) 0));
        sVar.e2.setInterpolator(h63.h);
        sVar.e2.start();
    }
}
