// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l8b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ m8b e;

    public l8b(m8b m8bVar, int i, int i2, int i3, int i4) {
        this.e = m8bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = vo2.f(1.0f, this.a, this.b);
        m8b m8bVar = this.e;
        m8bVar.r = f;
        m8bVar.s = vo2.f(1.0f, this.c, this.d);
        m8bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{m8bVar.r, m8bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        m8bVar.invalidate();
    }
}
