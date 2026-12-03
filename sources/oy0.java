// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oy0 extends View implements otb {
    public final /* synthetic */ qy0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy0(qy0 qy0Var, Context context) {
        super(context);
        this.a = qy0Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.n);
        setTranslationY(ol.n);
    }

    @Override // otb
    public final void updateColors() {
        qy0 qy0Var = this.a;
        Paint paint = qy0Var.d;
        try {
            bz0 bz0Var = qy0Var.a;
            if (bz0Var != null) {
                int e = bz0Var.e(wtb.w0(null, wtb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    ol.p3(qy0Var, e, true, null);
                    ol.j3(qy0Var, ol.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
