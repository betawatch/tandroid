// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u3b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ v3b e;

    public u3b(v3b v3bVar, int i, int i2, int i3, int i4) {
        this.e = v3bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = fn2.f(1.0f, this.a, this.b);
        v3b v3bVar = this.e;
        v3bVar.r = f;
        v3bVar.s = fn2.f(1.0f, this.c, this.d);
        v3bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{v3bVar.r, v3bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        v3bVar.invalidate();
    }
}
