// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dva implements nd6, qh3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public dva(View view) {
        this.a = view;
    }

    @Override // qh3
    public final void a() {
        View view = this.a;
        if (eva.g(view)) {
            return;
        }
        if (view instanceof fva) {
            ((fva) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // nd6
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
        return (obj instanceof dva) && ((dva) obj).a == this.a;
    }

    @Override // nd6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // nd6
    public final int getWidth() {
        return eva.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
