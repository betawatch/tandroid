// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r5b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ s5b e;

    public r5b(s5b s5bVar, int i, int i2, int i3, int i4) {
        this.e = s5bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = lo2.f(1.0f, this.a, this.b);
        s5b s5bVar = this.e;
        s5bVar.r = f;
        s5bVar.s = lo2.f(1.0f, this.c, this.d);
        s5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{s5bVar.r, s5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        s5bVar.invalidate();
    }
}
