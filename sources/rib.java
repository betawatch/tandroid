// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class rib extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ sib e;

    public rib(sib sibVar, int i, int i2, int i3, int i4) {
        this.e = sibVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = mr2.f(1.0f, this.a, this.b);
        sib sibVar = this.e;
        sibVar.r = f;
        sibVar.s = mr2.f(1.0f, this.c, this.d);
        sibVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{sibVar.r, sibVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        sibVar.invalidate();
    }
}
