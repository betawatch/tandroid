// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gib extends AnimatorListenerAdapter {
    public final /* synthetic */ il9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ hm6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ pfb f;
    public final /* synthetic */ oib h;

    public gib(oib oibVar, il9 il9Var, View view, hm6[] hm6VarArr, boolean[] zArr, RectF rectF, pfb pfbVar) {
        this.h = oibVar;
        this.a = il9Var;
        this.b = view;
        this.c = hm6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = pfbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        te6 te6Var;
        oib oibVar = this.h;
        pg4 pg4Var = oibVar.D1;
        pg4Var.setVisibility(4);
        pg4Var.setPaused(true);
        il9 il9Var = this.a;
        if (il9Var != null) {
            il9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        hm6 hm6Var = this.c[0];
        if (hm6Var != null) {
            hm6Var.setDrawStar(true);
        }
        super/*d01*/.C();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.b0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                oibVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            pfb pfbVar = this.f;
            if (pfbVar != null) {
                pfbVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null || (te6Var = launchActivity.z0) == null) {
            return;
        }
        te6Var.c(true);
    }
}
