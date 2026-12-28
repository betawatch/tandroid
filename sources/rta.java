// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rta implements ud6, gi3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public rta(View view) {
        this.a = view;
    }

    @Override // gi3
    public final void a() {
        View view = this.a;
        if (sta.g(view)) {
            return;
        }
        if (view instanceof tta) {
            ((tta) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // ud6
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
        float min = Math.min(nm.V1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof rta) && ((rta) obj).a == this.a;
    }

    @Override // ud6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // ud6
    public final int getWidth() {
        return sta.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
