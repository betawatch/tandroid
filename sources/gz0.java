// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gz0 extends View implements tie {
    public final /* synthetic */ iz0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz0(iz0 iz0Var, Context context) {
        super(context);
        this.a = iz0Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.n);
        setTranslationY(nm.n);
    }

    @Override // tie
    public final void updateColors() {
        iz0 iz0Var = this.a;
        Paint paint = iz0Var.d;
        try {
            uz0 uz0Var = iz0Var.a;
            if (uz0Var != null) {
                int e = uz0Var.e(aje.v0(null, aje.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    nm.t3(iz0Var, e, true, null);
                    nm.n3(iz0Var, nm.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
