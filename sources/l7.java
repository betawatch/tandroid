// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l7 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ t7 b;

    public l7(t7 t7Var, float f) {
        this.b = t7Var;
        this.a = f;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        t7 t7Var = this.b;
        t7Var.e.getViewTreeObserver().removeOnPreDrawListener(this);
        float x = t7Var.e.getX();
        float f = this.a;
        if (x != f) {
            n7 n7Var = t7Var.e;
            n7Var.setTranslationX(f - n7Var.getX());
        }
        t7Var.e.animate().translationX(0.0f).setDuration(250L).setStartDelay(0L).setInterpolator(f73.f).start();
        return true;
    }
}
