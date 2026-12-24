// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ixa implements ee6, nh3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public ixa(View view) {
        this.a = view;
    }

    @Override // nh3
    public final void a() {
        View view = this.a;
        if (jxa.g(view)) {
            return;
        }
        if (view instanceof kxa) {
            ((kxa) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // ee6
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
        float min = Math.min(bm.V1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ixa) && ((ixa) obj).a == this.a;
    }

    @Override // ee6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // ee6
    public final int getWidth() {
        return jxa.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
