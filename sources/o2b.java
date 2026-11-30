// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o2b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ p2b e;

    public o2b(p2b p2bVar, int i, int i2, int i3, int i4) {
        this.e = p2bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = en2.f(1.0f, this.a, this.b);
        p2b p2bVar = this.e;
        p2bVar.r = f;
        p2bVar.s = en2.f(1.0f, this.c, this.d);
        p2bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{p2bVar.r, p2bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        p2bVar.invalidate();
    }
}
