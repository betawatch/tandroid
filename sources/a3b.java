// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a3b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ b3b e;

    public a3b(b3b b3bVar, int i, int i2, int i3, int i4) {
        this.e = b3bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = en2.f(1.0f, this.a, this.b);
        b3b b3bVar = this.e;
        b3bVar.r = f;
        b3bVar.s = en2.f(1.0f, this.c, this.d);
        b3bVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{b3bVar.r, b3bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        b3bVar.invalidate();
    }
}
