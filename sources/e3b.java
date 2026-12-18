// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e3b implements wi6, fk3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public e3b(View view) {
        this.a = view;
    }

    @Override // fk3
    public final void a() {
        View view = this.a;
        if (f3b.g(view)) {
            return;
        }
        if (view instanceof g3b) {
            ((g3b) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // wi6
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
        float min = Math.min(cm.U1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e3b) && ((e3b) obj).a == this.a;
    }

    @Override // wi6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // wi6
    public final int getWidth() {
        return f3b.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
