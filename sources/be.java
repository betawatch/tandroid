// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class be {
    public AnimatorSet a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public final ed f;
    public View g;
    public md h;
    public boolean i;
    public final /* synthetic */ ce j;

    public be(ce ceVar) {
        this.j = ceVar;
        this.f = new ed(ceVar, (byte) 2);
    }

    public static void a(ArrayList arrayList, View view, float f) {
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator(2.5f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, view.getScaleX(), f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, view.getScaleY(), f);
        ofFloat.setDuration(220L).setInterpolator(decelerateInterpolator);
        ofFloat2.setDuration(220L).setInterpolator(decelerateInterpolator);
        arrayList.add(ofFloat);
        arrayList.add(ofFloat2);
    }

    public final void b() {
        if (this.h != null) {
            ViewTreeObserver viewTreeObserver = this.g.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.h);
            }
            this.h = null;
            this.g = null;
        }
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null) {
            this.a = null;
            animatorSet.cancel();
        }
        c();
    }

    public abstract void c();

    public final AnimatorSet d(float f, float f2, Animator animator) {
        ArrayList arrayList = new ArrayList();
        if (m()) {
            a(arrayList, this.j.Y0, f);
        }
        View j = j();
        if (j != null) {
            a(arrayList, j, f != 1.0f ? 0.8f : 1.0f);
        }
        View i = i();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i, (Property<View, Float>) View.ALPHA, i.getAlpha(), f2);
        ofFloat.setDuration(150L).setInterpolator(new DecelerateInterpolator(1.5f));
        arrayList.add(ofFloat);
        if (animator != null) {
            arrayList.add(animator);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public abstract ValueAnimator e();

    public abstract View f();

    public final void g() {
        if (this.b && this.c && this.d) {
            ce ceVar = this.j;
            Window window = ceVar.getWindow();
            View peekDecorView = window != null ? window.peekDecorView() : null;
            if (peekDecorView == null || !peekDecorView.isAttachedToWindow()) {
                int i = ce.k1;
                ceVar.c();
                return;
            }
            tg2 tg2Var = new tg2(peekDecorView, new ae((Object) this, this.e, (byte) 0), (byte) 23);
            peekDecorView.invalidate();
            if (Build.VERSION.SDK_INT >= 29) {
                sd.n(peekDecorView, tg2Var);
            } else {
                peekDecorView.postOnAnimation(tg2Var);
            }
        }
    }

    public abstract float h();

    public abstract View i();

    public View j() {
        return null;
    }

    public boolean m() {
        return true;
    }

    public abstract void n(int i);

    public abstract void o(View view);

    public abstract void p(WindowManager.LayoutParams layoutParams, boolean z);

    public abstract void q();

    public void k(boolean z) {
    }

    public void l(Window window, boolean z) {
    }
}
