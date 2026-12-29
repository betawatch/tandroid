// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lva implements yd6, hi3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public lva(View view) {
        this.a = view;
    }

    @Override // hi3
    public final void a() {
        View view = this.a;
        if (mva.g(view)) {
            return;
        }
        if (view instanceof nva) {
            ((nva) view).Y();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // yd6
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
        return (obj instanceof lva) && ((lva) obj).a == this.a;
    }

    @Override // yd6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // yd6
    public final int getWidth() {
        return mva.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
