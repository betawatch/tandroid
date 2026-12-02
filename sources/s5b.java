// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class s5b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ t5b e;

    public s5b(t5b t5bVar, int i, int i2, int i3, int i4) {
        this.e = t5bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = lo2.f(1.0f, this.a, this.b);
        t5b t5bVar = this.e;
        t5bVar.r = f;
        t5bVar.s = lo2.f(1.0f, this.c, this.d);
        t5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{t5bVar.r, t5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        t5bVar.invalidate();
    }
}
