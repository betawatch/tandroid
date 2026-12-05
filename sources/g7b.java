// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g7b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ h7b e;

    public g7b(h7b h7bVar, int i, int i2, int i3, int i4) {
        this.e = h7bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = mo2.f(1.0f, this.a, this.b);
        h7b h7bVar = this.e;
        h7bVar.r = f;
        h7bVar.s = mo2.f(1.0f, this.c, this.d);
        h7bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{h7bVar.r, h7bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        h7bVar.invalidate();
    }
}
