// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fra implements wa6, ug3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public fra(View view) {
        this.a = view;
    }

    @Override // ug3
    public final void a() {
        View view = this.a;
        if (gra.g(view)) {
            return;
        }
        if (view instanceof hra) {
            ((hra) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // wa6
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
        float min = Math.min(ol.S1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fra) && ((fra) obj).a == this.a;
    }

    @Override // wa6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // wa6
    public final int getWidth() {
        return gra.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
