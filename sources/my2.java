// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class my2 extends View {
    public final ly2 a;

    public my2(Context context, wue wueVar) {
        super(context);
        setVisibility(8);
        ly2 ly2Var = new ly2(wueVar, this, true);
        this.a = ly2Var;
        ly2Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        ly2 ly2Var = this.a;
        float f = ly2Var.k;
        return (f == 1.0f || !((i = ly2Var.c) == 0 || i == 1)) ? ly2Var.g == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
