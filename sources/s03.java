// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s03 extends View {
    public final r03 a;

    public s03(Context context, k0c k0cVar) {
        super(context);
        setVisibility(8);
        r03 r03Var = new r03(k0cVar, this, true);
        this.a = r03Var;
        r03Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        r03 r03Var = this.a;
        float f = r03Var.k;
        return (f == 1.0f || !((i = r03Var.c) == 0 || i == 1)) ? r03Var.g == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
