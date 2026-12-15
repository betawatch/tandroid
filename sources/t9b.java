// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t9b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ u9b e;

    public t9b(u9b u9bVar, int i, int i2, int i3, int i4) {
        this.e = u9bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = hp2.f(1.0f, this.a, this.b);
        u9b u9bVar = this.e;
        u9bVar.r = f;
        u9bVar.s = hp2.f(1.0f, this.c, this.d);
        u9bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{u9bVar.r, u9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        u9bVar.invalidate();
    }
}
