// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class iz2 extends View {
    public final hz2 a;

    public iz2(Context context, ysb ysbVar) {
        super(context);
        setVisibility(8);
        hz2 hz2Var = new hz2(this, true, ysbVar);
        this.a = hz2Var;
        hz2Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        hz2 hz2Var = this.a;
        float f = hz2Var.l;
        return (f == 1.0f || !((i = hz2Var.c) == 0 || i == 1)) ? hz2Var.h == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
