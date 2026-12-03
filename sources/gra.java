// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gra implements ya6, vg3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public gra(View view) {
        this.a = view;
    }

    @Override // vg3
    public final void a() {
        View view = this.a;
        if (hra.g(view)) {
            return;
        }
        if (view instanceof ira) {
            ((ira) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // ya6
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
        return (obj instanceof gra) && ((gra) obj).a == this.a;
    }

    @Override // ya6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // ya6
    public final int getWidth() {
        return hra.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
