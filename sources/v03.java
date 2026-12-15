// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v03 extends View {
    public final u03 a;

    public v03(Context context, cyb cybVar) {
        super(context);
        setVisibility(8);
        u03 u03Var = new u03(cybVar, this, true);
        this.a = u03Var;
        u03Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        u03 u03Var = this.a;
        float f = u03Var.k;
        return (f == 1.0f || !((i = u03Var.c) == 0 || i == 1)) ? u03Var.g == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
