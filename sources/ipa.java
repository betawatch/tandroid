// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ipa implements f96, hf3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public ipa(View view) {
        this.a = view;
    }

    @Override // hf3
    public final void a() {
        View view = this.a;
        if (jpa.g(view)) {
            return;
        }
        if (view instanceof kpa) {
            ((kpa) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // f96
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
        float min = Math.min(hl.S1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ipa) && ((ipa) obj).a == this.a;
    }

    @Override // f96
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // f96
    public final int getWidth() {
        return jpa.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
