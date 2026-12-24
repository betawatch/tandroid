// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qjb extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ rjb e;

    public qjb(rjb rjbVar, int i, int i2, int i3, int i4) {
        this.e = rjbVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = or2.f(1.0f, this.a, this.b);
        rjb rjbVar = this.e;
        rjbVar.r = f;
        rjbVar.s = or2.f(1.0f, this.c, this.d);
        rjbVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{rjbVar.r, rjbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        rjbVar.invalidate();
    }
}
