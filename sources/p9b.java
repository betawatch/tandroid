// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class p9b extends AnimatorListenerAdapter {
    public final /* synthetic */ sd9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ yf6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ w6b f;
    public final /* synthetic */ x9b h;

    public p9b(x9b x9bVar, sd9 sd9Var, View view, yf6[] yf6VarArr, boolean[] zArr, RectF rectF, w6b w6bVar) {
        this.h = x9bVar;
        this.a = sd9Var;
        this.b = view;
        this.c = yf6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = w6bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        l86 l86Var;
        x9b x9bVar = this.h;
        dc4 dc4Var = x9bVar.A1;
        dc4Var.setVisibility(4);
        dc4Var.setPaused(true);
        sd9 sd9Var = this.a;
        if (sd9Var != null) {
            sd9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        yf6 yf6Var = this.c[0];
        if (yf6Var != null) {
            yf6Var.setDrawStar(true);
        }
        super/*vy0*/.E();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                x9bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            w6b w6bVar = this.f;
            if (w6bVar != null) {
                w6bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null || (l86Var = launchActivity.w0) == null) {
            return;
        }
        l86Var.c(true);
    }
}
