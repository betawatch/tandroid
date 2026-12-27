// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t3b implements xj6, cl3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public t3b(View view) {
        this.a = view;
    }

    @Override // cl3
    public final void a() {
        View view = this.a;
        if (u3b.g(view)) {
            return;
        }
        if (view instanceof v3b) {
            ((v3b) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // xj6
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
        return (obj instanceof t3b) && ((t3b) obj).a == this.a;
    }

    @Override // xj6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // xj6
    public final int getWidth() {
        return u3b.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
