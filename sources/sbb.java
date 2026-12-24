// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class sbb extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ tbb e;

    public sbb(tbb tbbVar, int i, int i2, int i3, int i4) {
        this.e = tbbVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = fp2.f(1.0f, this.a, this.b);
        tbb tbbVar = this.e;
        tbbVar.r = f;
        tbbVar.s = fp2.f(1.0f, this.c, this.d);
        tbbVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{tbbVar.r, tbbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        tbbVar.invalidate();
    }
}
