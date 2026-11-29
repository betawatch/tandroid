// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class koa implements x86, eg3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public koa(View view) {
        this.a = view;
    }

    @Override // eg3
    public final void a() {
        View view = this.a;
        if (loa.g(view)) {
            return;
        }
        if (view instanceof moa) {
            ((moa) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // x86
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
        float min = Math.min(hm.R1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof koa) && ((koa) obj).a == this.a;
    }

    @Override // x86
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // x86
    public final int getWidth() {
        return loa.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
