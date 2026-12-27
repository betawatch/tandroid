// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kib extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ lib e;

    public kib(lib libVar, int i, int i2, int i3, int i4) {
        this.e = libVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = fr2.f(1.0f, this.a, this.b);
        lib libVar = this.e;
        libVar.r = f;
        libVar.s = fr2.f(1.0f, this.c, this.d);
        libVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{libVar.r, libVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        libVar.invalidate();
    }
}
