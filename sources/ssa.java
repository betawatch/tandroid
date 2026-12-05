// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ssa implements ib6, ug3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public ssa(View view) {
        this.a = view;
    }

    @Override // ug3
    public final void a() {
        View view = this.a;
        if (tsa.g(view)) {
            return;
        }
        if (view instanceof usa) {
            ((usa) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // ib6
    public final int b(boolean z) {
        return 0;
    }

    public final void c(float f, float f2) {
        float f3 = this.c;
        if (f3 == f && this.d == f2) {
            return;
        }
        View view = this.a;
        if (f3 == 1.0f) {
            this.e = view.getAlpha();
        }
        this.c = f;
        this.d = f2;
        view.setAlpha(this.e * f);
        float min = Math.min(pl.T1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ssa) && ((ssa) obj).a == this.a;
    }

    @Override // ib6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // ib6
    public final int getWidth() {
        return tsa.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
