// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cy0 extends View implements xsb {
    public final /* synthetic */ ey0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy0(ey0 ey0Var, Context context) {
        super(context);
        this.a = ey0Var;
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

    @Override // xsb
    public final void updateColors() {
        ey0 ey0Var = this.a;
        Paint paint = ey0Var.d;
        try {
            py0 py0Var = ey0Var.a;
            if (py0Var != null) {
                int e = py0Var.e(etb.w0(null, etb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    gl.p3(ey0Var, e, true, null);
                    gl.j3(ey0Var, gl.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
