// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i03 extends View {
    public final h03 a;

    public i03(Context context, ewb ewbVar) {
        super(context);
        setVisibility(8);
        h03 h03Var = new h03(this, true, ewbVar);
        this.a = h03Var;
        h03Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        h03 h03Var = this.a;
        float f = h03Var.l;
        return (f == 1.0f || !((i = h03Var.c) == 0 || i == 1)) ? h03Var.h == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
