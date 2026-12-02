// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gra implements xa6, ug3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public gra(View view) {
        this.a = view;
    }

    @Override // ug3
    public final void a() {
        View view = this.a;
        if (hra.g(view)) {
            return;
        }
        if (view instanceof ira) {
            ((ira) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // xa6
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
        float min = Math.min(ol.S1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof gra) && ((gra) obj).a == this.a;
    }

    @Override // xa6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // xa6
    public final int getWidth() {
        return hra.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
