// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a23 extends View {
    public final z13 a;

    public a23(Context context, f6c f6cVar) {
        super(context);
        setVisibility(8);
        z13 z13Var = new z13(f6cVar, this, true);
        this.a = z13Var;
        z13Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        z13 z13Var = this.a;
        float f = z13Var.k;
        return (f == 1.0f || !((i = z13Var.c) == 0 || i == 1)) ? z13Var.g == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
        this.a.y = i;
    }

    public void setReverse(boolean z) {
        this.a.B = z;
    }
}
