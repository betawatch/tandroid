// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fta implements nb6, ah3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public fta(View view) {
        this.a = view;
    }

    @Override // ah3
    public final void a() {
        View view = this.a;
        if (gta.g(view)) {
            return;
        }
        if (view instanceof hta) {
            ((hta) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // nb6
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
        float min = Math.min(ul.T1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fta) && ((fta) obj).a == this.a;
    }

    @Override // nb6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // nb6
    public final int getWidth() {
        return gta.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
