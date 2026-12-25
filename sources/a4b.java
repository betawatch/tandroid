// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a4b implements dk6, il3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public a4b(View view) {
        this.a = view;
    }

    @Override // il3
    public final void a() {
        View view = this.a;
        if (b4b.g(view)) {
            return;
        }
        if (view instanceof c4b) {
            ((c4b) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // dk6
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
        float min = Math.min(cn.V1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a4b) && ((a4b) obj).a == this.a;
    }

    @Override // dk6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // dk6
    public final int getWidth() {
        return b4b.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
