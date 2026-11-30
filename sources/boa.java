// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class boa implements c86, ef3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public boa(View view) {
        this.a = view;
    }

    @Override // ef3
    public final void a() {
        View view = this.a;
        if (coa.g(view)) {
            return;
        }
        if (view instanceof doa) {
            ((doa) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // c86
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
        float min = Math.min(gl.S1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof boa) && ((boa) obj).a == this.a;
    }

    @Override // c86
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // c86
    public final int getWidth() {
        return coa.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
