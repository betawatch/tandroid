// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pqa implements da6, bg3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public pqa(View view) {
        this.a = view;
    }

    @Override // bg3
    public final void a() {
        View view = this.a;
        if (qqa.g(view)) {
            return;
        }
        if (view instanceof rqa) {
            ((rqa) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // da6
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
        return (obj instanceof pqa) && ((pqa) obj).a == this.a;
    }

    @Override // da6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // da6
    public final int getWidth() {
        return qqa.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
