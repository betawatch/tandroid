// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j36 implements e2d {
    public final /* synthetic */ s a;

    public /* synthetic */ j36(s sVar) {
        this.a = sVar;
    }

    public final void a(float f) {
        x6a x6aVar;
        s sVar = this.a;
        if (sVar.V == null || (x6aVar = sVar.b0) == null) {
            return;
        }
        float max = Math.max(1.01f, Math.min(10.0f, x6aVar.d));
        ValueAnimator valueAnimator = sVar.b2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        f2d f2dVar = sVar.Z1;
        if (f2dVar != null && f2dVar.K && f2dVar.L) {
            float max2 = Math.max(1.0f, Math.min(max, f));
            sVar.a2 = max2;
            float f2 = (max2 - 1.0f) / (max - 1.0f);
            sVar.D0 = f2;
            sVar.V.E(f2);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat((float) Math.log(sVar.a2), (float) Math.log(Math.max(1.0f, Math.min(max, f))));
        sVar.b2 = ofFloat;
        ofFloat.addUpdateListener(new rp1(sVar, max, (byte) 6));
        sVar.b2.setDuration(260L);
        sVar.b2.addListener(new n36(sVar, (byte) 0));
        sVar.b2.setInterpolator(m93.h);
        sVar.b2.start();
    }
}
