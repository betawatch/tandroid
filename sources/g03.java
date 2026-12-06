// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g03 extends View {
    public final f03 a;

    public g03(Context context, nvb nvbVar) {
        super(context);
        setVisibility(8);
        f03 f03Var = new f03(this, true, nvbVar);
        this.a = f03Var;
        f03Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        f03 f03Var = this.a;
        float f = f03Var.l;
        return (f == 1.0f || !((i = f03Var.c) == 0 || i == 1)) ? f03Var.h == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
