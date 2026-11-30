// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rx0 extends View implements hqb {
    public final /* synthetic */ tx0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx0(tx0 tx0Var, Context context) {
        super(context);
        this.a = tx0Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.n);
        setTranslationY(gl.n);
    }

    @Override // hqb
    public final void updateColors() {
        tx0 tx0Var = this.a;
        Paint paint = tx0Var.d;
        try {
            ey0 ey0Var = tx0Var.a;
            if (ey0Var != null) {
                int e = ey0Var.e(pqb.w0(null, pqb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    gl.p3(tx0Var, e, true, null);
                    gl.j3(tx0Var, gl.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
