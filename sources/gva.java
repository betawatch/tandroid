// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gva implements pd6, qh3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public gva(View view) {
        this.a = view;
    }

    @Override // qh3
    public final void a() {
        View view = this.a;
        if (hva.g(view)) {
            return;
        }
        if (view instanceof iva) {
            ((iva) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // pd6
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
        return (obj instanceof gva) && ((gva) obj).a == this.a;
    }

    @Override // pd6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // pd6
    public final int getWidth() {
        return hva.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
