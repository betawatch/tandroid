// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t23 extends View {
    public final s23 a;

    public t23(Context context, bqd bqdVar) {
        super(context);
        setVisibility(8);
        s23 s23Var = new s23(bqdVar, this, true);
        this.a = s23Var;
        s23Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        s23 s23Var = this.a;
        float f = s23Var.k;
        return (f == 1.0f || !((i = s23Var.c) == 0 || i == 1)) ? s23Var.g == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
