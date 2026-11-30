// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ny2 extends View {
    public final my2 a;

    public ny2(Context context, kqb kqbVar) {
        super(context);
        setVisibility(8);
        my2 my2Var = new my2(this, true, kqbVar);
        this.a = my2Var;
        my2Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        my2 my2Var = this.a;
        float f = my2Var.l;
        return (f == 1.0f || !((i = my2Var.c) == 0 || i == 1)) ? my2Var.h == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
