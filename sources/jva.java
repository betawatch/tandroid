// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jva implements sd6, qh3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public jva(View view) {
        this.a = view;
    }

    @Override // qh3
    public final void a() {
        View view = this.a;
        if (kva.g(view)) {
            return;
        }
        if (view instanceof lva) {
            ((lva) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // sd6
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
        float min = Math.min(bm.U1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof jva) && ((jva) obj).a == this.a;
    }

    @Override // sd6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // sd6
    public final int getWidth() {
        return kva.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
