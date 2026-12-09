// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cua implements sc6, fh3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public cua(View view) {
        this.a = view;
    }

    @Override // fh3
    public final void a() {
        View view = this.a;
        if (dua.g(view)) {
            return;
        }
        if (view instanceof eua) {
            ((eua) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // sc6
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
        float min = Math.min(bm.U1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cua) && ((cua) obj).a == this.a;
    }

    @Override // sc6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // sc6
    public final int getWidth() {
        return dua.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
