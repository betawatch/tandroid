// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qqa implements da6, bg3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public qqa(View view) {
        this.a = view;
    }

    @Override // bg3
    public final void a() {
        View view = this.a;
        if (rqa.g(view)) {
            return;
        }
        if (view instanceof sqa) {
            ((sqa) view).X();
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
        return (obj instanceof qqa) && ((qqa) obj).a == this.a;
    }

    @Override // da6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // da6
    public final int getWidth() {
        return rqa.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
