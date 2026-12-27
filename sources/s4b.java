// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s4b implements zj6, dl3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public s4b(View view) {
        this.a = view;
    }

    @Override // dl3
    public final void a() {
        View view = this.a;
        if (t4b.g(view)) {
            return;
        }
        if (view instanceof u4b) {
            ((u4b) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // zj6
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
        float min = Math.min(an.V1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof s4b) && ((s4b) obj).a == this.a;
    }

    @Override // zj6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // zj6
    public final int getWidth() {
        return t4b.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
