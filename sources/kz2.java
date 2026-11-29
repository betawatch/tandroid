// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kz2 extends View {
    public final jz2 a;

    public kz2(Context context, wqb wqbVar) {
        super(context);
        setVisibility(8);
        jz2 jz2Var = new jz2(this, true, wqbVar);
        this.a = jz2Var;
        jz2Var.F = true;
    }

    public float getEnterProgress() {
        int i;
        jz2 jz2Var = this.a;
        float f = jz2Var.l;
        return (f == 1.0f || !((i = jz2Var.c) == 0 || i == 1)) ? jz2Var.h == 0 ? 0.0f : 1.0f : i == 0 ? f : 1.0f - f;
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
