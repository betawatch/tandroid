// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n5b extends AnimatorListenerAdapter {
    public final /* synthetic */ ca9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ hd6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ x2b f;
    public final /* synthetic */ v5b h;

    public n5b(v5b v5bVar, ca9 ca9Var, View view, hd6[] hd6VarArr, boolean[] zArr, RectF rectF, x2b x2bVar) {
        this.h = v5bVar;
        this.a = ca9Var;
        this.b = view;
        this.c = hd6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = x2bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        u56 u56Var;
        v5b v5bVar = this.h;
        ib4 ib4Var = v5bVar.A1;
        ib4Var.setVisibility(4);
        ib4Var.setPaused(true);
        ca9 ca9Var = this.a;
        if (ca9Var != null) {
            ca9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        hd6 hd6Var = this.c[0];
        if (hd6Var != null) {
            hd6Var.setDrawStar(true);
        }
        super/*ky0*/.E();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                v5bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            x2b x2bVar = this.f;
            if (x2bVar != null) {
                x2bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null || (u56Var = launchActivity.w0) == null) {
            return;
        }
        u56Var.c(true);
    }
}
