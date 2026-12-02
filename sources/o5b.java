// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class o5b extends AnimatorListenerAdapter {
    public final /* synthetic */ da9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ id6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ y2b f;
    public final /* synthetic */ w5b h;

    public o5b(w5b w5bVar, da9 da9Var, View view, id6[] id6VarArr, boolean[] zArr, RectF rectF, y2b y2bVar) {
        this.h = w5bVar;
        this.a = da9Var;
        this.b = view;
        this.c = id6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = y2bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        v56 v56Var;
        w5b w5bVar = this.h;
        jb4 jb4Var = w5bVar.A1;
        jb4Var.setVisibility(4);
        jb4Var.setPaused(true);
        da9 da9Var = this.a;
        if (da9Var != null) {
            da9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        id6 id6Var = this.c[0];
        if (id6Var != null) {
            id6Var.setDrawStar(true);
        }
        super/*ky0*/.E();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                w5bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            y2b y2bVar = this.f;
            if (y2bVar != null) {
                y2bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null || (v56Var = launchActivity.w0) == null) {
            return;
        }
        v56Var.c(true);
    }
}
