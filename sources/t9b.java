// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class t9b extends AnimatorListenerAdapter {
    public final /* synthetic */ wd9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ bg6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ a7b f;
    public final /* synthetic */ bab h;

    public t9b(bab babVar, wd9 wd9Var, View view, bg6[] bg6VarArr, boolean[] zArr, RectF rectF, a7b a7bVar) {
        this.h = babVar;
        this.a = wd9Var;
        this.b = view;
        this.c = bg6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = a7bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o86 o86Var;
        bab babVar = this.h;
        gc4 gc4Var = babVar.A1;
        gc4Var.setVisibility(4);
        gc4Var.setPaused(true);
        wd9 wd9Var = this.a;
        if (wd9Var != null) {
            wd9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        bg6 bg6Var = this.c[0];
        if (bg6Var != null) {
            bg6Var.setDrawStar(true);
        }
        super/*vy0*/.F();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                babVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            a7b a7bVar = this.f;
            if (a7bVar != null) {
                a7bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null || (o86Var = launchActivity.w0) == null) {
            return;
        }
        o86Var.c(true);
    }
}
