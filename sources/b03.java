// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b03 extends View {
    public final a03 a;

    public b03(Context context, ule uleVar) {
        super(context);
        setVisibility(8);
        a03 a03Var = new a03(uleVar, this, true);
        this.a = a03Var;
        a03Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        a03 a03Var = this.a;
        float f = a03Var.k;
        return (f == 1.0f || !((i = a03Var.c) == 0 || i == 1)) ? a03Var.g == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
