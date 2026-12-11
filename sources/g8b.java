// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g8b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ h8b e;

    public g8b(h8b h8bVar, int i, int i2, int i3, int i4) {
        this.e = h8bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = vo2.f(1.0f, this.a, this.b);
        h8b h8bVar = this.e;
        h8bVar.r = f;
        h8bVar.s = vo2.f(1.0f, this.c, this.d);
        h8bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{h8bVar.r, h8bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        h8bVar.invalidate();
    }
}
