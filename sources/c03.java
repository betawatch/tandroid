// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class c03 extends View {
    public final b03 a;

    public c03(Context context, stb stbVar) {
        super(context);
        setVisibility(8);
        b03 b03Var = new b03(this, true, stbVar);
        this.a = b03Var;
        b03Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        b03 b03Var = this.a;
        float f = b03Var.l;
        return (f == 1.0f || !((i = b03Var.c) == 0 || i == 1)) ? b03Var.h == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
