// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c33 extends View {
    public final b33 a;

    public c33(Context context, h8c h8cVar) {
        super(context);
        setVisibility(8);
        b33 b33Var = new b33(h8cVar, this, true);
        this.a = b33Var;
        b33Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        b33 b33Var = this.a;
        float f = b33Var.k;
        return (f == 1.0f || !((i = b33Var.c) == 0 || i == 1)) ? b33Var.g == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
