// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class mjb extends AnimatorListenerAdapter {
    public final /* synthetic */ nm9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ qm6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ ugb f;
    public final /* synthetic */ ujb h;

    public mjb(ujb ujbVar, nm9 nm9Var, View view, qm6[] qm6VarArr, boolean[] zArr, RectF rectF, ugb ugbVar) {
        this.h = ujbVar;
        this.a = nm9Var;
        this.b = view;
        this.c = qm6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = ugbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        df6 df6Var;
        ujb ujbVar = this.h;
        xg4 xg4Var = ujbVar.D1;
        xg4Var.setVisibility(4);
        xg4Var.setPaused(true);
        nm9 nm9Var = this.a;
        if (nm9Var != null) {
            nm9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        qm6 qm6Var = this.c[0];
        if (qm6Var != null) {
            qm6Var.setDrawStar(true);
        }
        super/*i01*/.D();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.b0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                ujbVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            ugb ugbVar = this.f;
            if (ugbVar != null) {
                ugbVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity == null || (df6Var = launchActivity.z0) == null) {
            return;
        }
        df6Var.c(true);
    }
}
