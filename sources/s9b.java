// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s9b extends AnimatorListenerAdapter {
    public final /* synthetic */ vd9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ag6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ z6b f;
    public final /* synthetic */ aab h;

    public s9b(aab aabVar, vd9 vd9Var, View view, ag6[] ag6VarArr, boolean[] zArr, RectF rectF, z6b z6bVar) {
        this.h = aabVar;
        this.a = vd9Var;
        this.b = view;
        this.c = ag6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = z6bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        n86 n86Var;
        aab aabVar = this.h;
        fc4 fc4Var = aabVar.A1;
        fc4Var.setVisibility(4);
        fc4Var.setPaused(true);
        vd9 vd9Var = this.a;
        if (vd9Var != null) {
            vd9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        ag6 ag6Var = this.c[0];
        if (ag6Var != null) {
            ag6Var.setDrawStar(true);
        }
        super/*vy0*/.F();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                aabVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            z6b z6bVar = this.f;
            if (z6bVar != null) {
                z6bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null || (n86Var = launchActivity.w0) == null) {
            return;
        }
        n86Var.c(true);
    }
}
