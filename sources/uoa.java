// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uoa implements ka6, pg3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public uoa(View view) {
        this.a = view;
    }

    @Override // pg3
    public final void a() {
        View view = this.a;
        if (voa.g(view)) {
            return;
        }
        if (view instanceof woa) {
            ((woa) view).Y();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // ka6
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
        float min = Math.min(pm.V1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof uoa) && ((uoa) obj).a == this.a;
    }

    @Override // ka6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // ka6
    public final int getWidth() {
        return voa.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
