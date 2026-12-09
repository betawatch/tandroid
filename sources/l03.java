// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l03 extends View {
    public final k03 a;

    public l03(Context context, iwb iwbVar) {
        super(context);
        setVisibility(8);
        k03 k03Var = new k03(this, true, iwbVar);
        this.a = k03Var;
        k03Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        k03 k03Var = this.a;
        float f = k03Var.l;
        return (f == 1.0f || !((i = k03Var.c) == 0 || i == 1)) ? k03Var.h == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
