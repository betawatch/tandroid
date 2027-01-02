// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds5 implements snf {
    public final /* synthetic */ s a;

    public /* synthetic */ ds5(s sVar) {
        this.a = sVar;
    }

    public final void a(float f) {
        uo9 uo9Var;
        s sVar = this.a;
        if (sVar.W == null || (uo9Var = sVar.c0) == null) {
            return;
        }
        float max = Math.max(1.01f, Math.min(10.0f, uo9Var.d));
        ValueAnimator valueAnimator = sVar.f2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        tnf tnfVar = sVar.d2;
        if (tnfVar != null && tnfVar.K && tnfVar.L) {
            float max2 = Math.max(1.0f, Math.min(max, f));
            sVar.e2 = max2;
            float f2 = (max2 - 1.0f) / (max - 1.0f);
            sVar.E0 = f2;
            sVar.W.G(f2);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat((float) Math.log(sVar.e2), (float) Math.log(Math.max(1.0f, Math.min(max, f))));
        sVar.f2 = ofFloat;
        ofFloat.addUpdateListener(new zm1(sVar, max, (byte) 6));
        sVar.f2.setDuration(260L);
        sVar.f2.addListener(new hs5(sVar, (byte) 0));
        sVar.f2.setInterpolator(q33.h);
        sVar.f2.start();
    }
}
