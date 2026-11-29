// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u2b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ v2b e;

    public u2b(v2b v2bVar, int i, int i2, int i3, int i4) {
        this.e = v2bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = co2.f(1.0f, this.a, this.b);
        v2b v2bVar = this.e;
        v2bVar.r = f;
        v2bVar.s = co2.f(1.0f, this.c, this.d);
        v2bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{v2bVar.r, v2bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        v2bVar.invalidate();
    }
}
