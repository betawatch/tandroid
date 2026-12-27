// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jjb extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ kjb e;

    public jjb(kjb kjbVar, int i, int i2, int i3, int i4) {
        this.e = kjbVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = gr2.f(1.0f, this.a, this.b);
        kjb kjbVar = this.e;
        kjbVar.r = f;
        kjbVar.s = gr2.f(1.0f, this.c, this.d);
        kjbVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{kjbVar.r, kjbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        kjbVar.invalidate();
    }
}
