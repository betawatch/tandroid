// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class oy0 extends View implements ptb {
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

    @Override // ptb
    public final void updateColors() {
        qy0 qy0Var = this.a;
        Paint paint = qy0Var.d;
        try {
            bz0 bz0Var = qy0Var.a;
            if (bz0Var != null) {
                int e = bz0Var.e(xtb.w0(null, xtb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    ol.p3(qy0Var, e, true, null);
                    ol.j3(qy0Var, ol.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
