// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u4b extends AnimatorListenerAdapter {
    public final /* synthetic */ k99 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ oc6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ e2b f;
    public final /* synthetic */ c5b h;

    public u4b(c5b c5bVar, k99 k99Var, View view, oc6[] oc6VarArr, boolean[] zArr, RectF rectF, e2b e2bVar) {
        this.h = c5bVar;
        this.a = k99Var;
        this.b = view;
        this.c = oc6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = e2bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        b56 b56Var;
        c5b c5bVar = this.h;
        pa4 pa4Var = c5bVar.A1;
        pa4Var.setVisibility(4);
        pa4Var.setPaused(true);
        k99 k99Var = this.a;
        if (k99Var != null) {
            k99Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        oc6 oc6Var = this.c[0];
        if (oc6Var != null) {
            oc6Var.setDrawStar(true);
        }
        super/*yx0*/.F();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                c5bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            e2b e2bVar = this.f;
            if (e2bVar != null) {
                e2bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null || (b56Var = launchActivity.w0) == null) {
            return;
        }
        b56Var.c(true);
    }
}
