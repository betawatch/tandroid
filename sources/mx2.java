// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mx2 extends View {
    public final lx2 a;

    public mx2(Context context, ave aveVar) {
        super(context);
        setVisibility(8);
        lx2 lx2Var = new lx2(aveVar, this, true);
        this.a = lx2Var;
        lx2Var.E = true;
    }

    public float getEnterProgress() {
        int i;
        lx2 lx2Var = this.a;
        float f = lx2Var.k;
        return (f == 1.0f || !((i = lx2Var.c) == 0 || i == 1)) ? lx2Var.g == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
