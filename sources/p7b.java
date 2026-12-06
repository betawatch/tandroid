// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p7b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ q7b e;

    public p7b(q7b q7bVar, int i, int i2, int i3, int i4) {
        this.e = q7bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = qo2.f(1.0f, this.a, this.b);
        q7b q7bVar = this.e;
        q7bVar.r = f;
        q7bVar.s = qo2.f(1.0f, this.c, this.d);
        q7bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{q7bVar.r, q7bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        q7bVar.invalidate();
    }
}
