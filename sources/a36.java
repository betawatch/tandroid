// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a36 implements jle {
    public final /* synthetic */ s a;

    public /* synthetic */ a36(s sVar) {
        this.a = sVar;
    }

    public final void a(float f) {
        q6a q6aVar;
        s sVar = this.a;
        if (sVar.V == null || (q6aVar = sVar.b0) == null) {
            return;
        }
        float max = Math.max(1.01f, Math.min(10.0f, q6aVar.d));
        ValueAnimator valueAnimator = sVar.e2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        kle kleVar = sVar.c2;
        if (kleVar != null && kleVar.K && kleVar.L) {
            float max2 = Math.max(1.0f, Math.min(max, f));
            sVar.d2 = max2;
            float f2 = (max2 - 1.0f) / (max - 1.0f);
            sVar.D0 = f2;
            sVar.V.G(f2);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat((float) Math.log(sVar.d2), (float) Math.log(Math.max(1.0f, Math.min(max, f))));
        sVar.e2 = ofFloat;
        ofFloat.addUpdateListener(new lp1(sVar, max, (byte) 6));
        sVar.e2.setDuration(260L);
        sVar.e2.addListener(new e36(sVar, (byte) 0));
        sVar.e2.setInterpolator(d93.h);
        sVar.e2.start();
    }
}
