// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class shb extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ thb e;

    public shb(thb thbVar, int i, int i2, int i3, int i4) {
        this.e = thbVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = lq2.f(1.0f, this.a, this.b);
        thb thbVar = this.e;
        thbVar.r = f;
        thbVar.s = lq2.f(1.0f, this.c, this.d);
        thbVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{thbVar.r, thbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        thbVar.invalidate();
    }
}
