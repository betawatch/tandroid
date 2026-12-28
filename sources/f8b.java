// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f8b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ g8b e;

    public f8b(g8b g8bVar, int i, int i2, int i3, int i4) {
        this.e = g8bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = ro2.f(1.0f, this.a, this.b);
        g8b g8bVar = this.e;
        g8bVar.r = f;
        g8bVar.s = ro2.f(1.0f, this.c, this.d);
        g8bVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{g8bVar.r, g8bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        g8bVar.invalidate();
    }
}
