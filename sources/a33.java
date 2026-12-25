// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a33 extends View {
    public final z23 a;

    public a33(Context context, z6c z6cVar) {
        super(context);
        setVisibility(8);
        z23 z23Var = new z23(z6cVar, this, true);
        this.a = z23Var;
        z23Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        z23 z23Var = this.a;
        float f = z23Var.k;
        return (f == 1.0f || !((i = z23Var.c) == 0 || i == 1)) ? z23Var.g == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
