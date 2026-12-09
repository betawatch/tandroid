// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h8b extends AnimatorListenerAdapter {
    public final /* synthetic */ zc9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ df6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ o5b f;
    public final /* synthetic */ p8b h;

    public h8b(p8b p8bVar, zc9 zc9Var, View view, df6[] df6VarArr, boolean[] zArr, RectF rectF, o5b o5bVar) {
        this.h = p8bVar;
        this.a = zc9Var;
        this.b = view;
        this.c = df6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = o5bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        s76 s76Var;
        p8b p8bVar = this.h;
        qb4 qb4Var = p8bVar.A1;
        qb4Var.setVisibility(4);
        qb4Var.setPaused(true);
        zc9 zc9Var = this.a;
        if (zc9Var != null) {
            zc9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        df6 df6Var = this.c[0];
        if (df6Var != null) {
            df6Var.setDrawStar(true);
        }
        super/*vy0*/.F();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                p8bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            o5b o5bVar = this.f;
            if (o5bVar != null) {
                o5bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null || (s76Var = launchActivity.w0) == null) {
            return;
        }
        s76Var.c(true);
    }
}
