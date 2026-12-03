// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class b03 extends View {
    public final a03 a;

    public b03(Context context, stb stbVar) {
        super(context);
        setVisibility(8);
        a03 a03Var = new a03(this, true, stbVar);
        this.a = a03Var;
        a03Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        a03 a03Var = this.a;
        float f = a03Var.l;
        return (f == 1.0f || !((i = a03Var.c) == 0 || i == 1)) ? a03Var.h == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
