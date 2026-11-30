// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class py2 extends View {
    public final oy2 a;

    public py2(Context context, trb trbVar) {
        super(context);
        setVisibility(8);
        oy2 oy2Var = new oy2(this, true, trbVar);
        this.a = oy2Var;
        oy2Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        oy2 oy2Var = this.a;
        float f = oy2Var.l;
        return (f == 1.0f || !((i = oy2Var.c) == 0 || i == 1)) ? oy2Var.h == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.a(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.d(getMeasuredHeight(), getMeasuredWidth());
    }

    public void setGravity(int i) {
        this.a.z = i;
    }

    public void setReverse(boolean z) {
        this.a.C = z;
    }
}
