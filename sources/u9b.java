// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u9b extends AnimatorListenerAdapter {
    public final /* synthetic */ ye9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ hg6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ d7b f;
    public final /* synthetic */ cab h;

    public u9b(cab cabVar, ye9 ye9Var, View view, hg6[] hg6VarArr, boolean[] zArr, RectF rectF, d7b d7bVar) {
        this.h = cabVar;
        this.a = ye9Var;
        this.b = view;
        this.c = hg6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = d7bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        x86 x86Var;
        cab cabVar = this.h;
        zc4 zc4Var = cabVar.D1;
        zc4Var.setVisibility(4);
        zc4Var.setPaused(true);
        ye9 ye9Var = this.a;
        if (ye9Var != null) {
            ye9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        hg6 hg6Var = this.c[0];
        if (hg6Var != null) {
            hg6Var.setDrawStar(true);
        }
        super/*dz0*/.C();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.b0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                cabVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            d7b d7bVar = this.f;
            if (d7bVar != null) {
                d7bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null || (x86Var = launchActivity.z0) == null) {
            return;
        }
        x86Var.c(true);
    }
}
