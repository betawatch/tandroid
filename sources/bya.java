// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bya extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ cya e;

    public bya(cya cyaVar, int i, int i2, int i3, int i4) {
        this.e = cyaVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = im2.f(1.0f, this.a, this.b);
        cya cyaVar = this.e;
        cyaVar.r = f;
        cyaVar.s = im2.f(1.0f, this.c, this.d);
        cyaVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{cyaVar.r, cyaVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        cyaVar.invalidate();
    }
}
